package com.neha.tracker.service;

import com.neha.tracker.model.LeetCodeStats;
import org.springframework.stereotype.Service;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;

@Service
public class LeetCodeService {

  public LeetCodeStats getStats(String username) throws Exception {

    String query = """
        {
          matchedUser(username: "%s") {
            tagProblemCounts {
              advanced {
                tagName
              }
              intermediate {
                tagName
              }
              fundamental {
                tagName
              }
            }
            submitStats {
              acSubmissionNum {
                difficulty
                count
              }
            }
            userCalendar {
              totalActiveDays
            }
          }
        }
        """.formatted(username);

    HttpURLConnection conn = (HttpURLConnection) new URL("https://leetcode.com/graphql").openConnection();

    conn.setRequestMethod("POST");
    conn.setRequestProperty("Content-Type", "application/json");
    conn.setDoOutput(true);

    String body = "{\"query\":\"" + query.replace("\n", "") + "\"}";
    conn.getOutputStream().write(body.getBytes());

    BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream()));
    String response = br.lines().reduce("", String::concat);

    ObjectMapper mapper = new ObjectMapper();
    JsonNode root = mapper.readTree(response);

    JsonNode stats = root.path("data")
        .path("matchedUser")
        .path("submitStats")
        .path("acSubmissionNum");

    int easy = 0, medium = 0, hard = 0;

    for (JsonNode node : stats) {
      switch (node.get("difficulty").asText()) {
        case "Easy" -> easy = node.get("count").asInt();
        case "Medium" -> medium = node.get("count").asInt();
        case "Hard" -> hard = node.get("count").asInt();
      }
    }

    JsonNode matchedUser = root.path("data").path("matchedUser");
    int totalActiveDays = matchedUser.path("userCalendar").path("totalActiveDays").asInt(0);

    JsonNode tags = matchedUser.path("tagProblemCounts");
    int advanced = tags.path("advanced").size();
    int intermediate = tags.path("intermediate").size();
    int fundamental = tags.path("fundamental").size();

    return new LeetCodeStats(easy, medium, hard, totalActiveDays, advanced, intermediate, fundamental);
  }
}