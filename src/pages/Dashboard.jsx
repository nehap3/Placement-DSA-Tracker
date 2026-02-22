import { useEffect, useState } from "react";
import { useNavigate } from "react-router-dom";
import API from "../services/api";
import { Bar } from "react-chartjs-2";
import { Chart as ChartJS, BarElement, CategoryScale, LinearScale } from "chart.js";

ChartJS.register(BarElement, CategoryScale, LinearScale);

export default function Dashboard() {
  const navigate = useNavigate();
  const token = localStorage.getItem("token");

  const [msg, setMsg] = useState("");
  const [userId, setUserId] = useState(null);
  const [leetCodeUsername, setLeetCodeUsername] = useState(null);
  const [striverTopics, setStriverTopics] = useState([]);
  const [userTopics, setUserTopics] = useState([]);
  const [lc, setLc] = useState({});

  const [topic, setTopic] = useState("");
  const [attempted, setAttempted] = useState("");
  const [correct, setCorrect] = useState("");

  // New State for UI Input
  const [inputLcUsername, setInputLcUsername] = useState("");

  const headers = { Authorization: `Bearer ${token}` };

  // ⭐ profile
  useEffect(() => {
    API.get("/users/profile", { headers })
      .then(res => {
        setMsg(typeof res.data === 'string' ? res.data : `Welcome ${res.data.username || ''}`);
        if (typeof res.data === 'object') {
          if (res.data.id) setUserId(res.data.id);
          if (res.data.leetcodeUsername) setLeetCodeUsername(res.data.leetcodeUsername);
        }
      })
      .catch(() => setMsg("Welcome"));
  }, []);

  // ⭐ Striver sheet topics
  useEffect(() => {
    API.get("/striver").then(res => {
      setStriverTopics(res.data);
    });
  }, []);

  // ⭐ LeetCode Stats (Dynamic)
  useEffect(() => {
    const username = leetCodeUsername || "neha0307";
    API.get(`/leetcode/${username}`)
      .then(res => setLc(res.data))
      .catch(err => console.error("Could not fetch LeetCode data", err));
  }, [leetCodeUsername]);

  // ⭐ user topics
  useEffect(() => {
    const uid = userId || 1;
    API.get(`/topics/user/${uid}`).then(res => {
      setUserTopics(res.data);
    }).catch(err => console.error("Could not fetch User topics", err));
  }, [userId]);

  const fetchTopics = () => {
    const uid = userId || 1;
    API.get(`/topics/user/${uid}`).then(res => {
      setUserTopics(res.data);
    });
  };

  const addTopic = async () => {
    if (!topic) return alert("Select topic");
    await API.post("/topics", {
      topicName: topic,
      attempted,
      correct,
      user: { id: userId || 1 }
    });
    setTopic("");
    setAttempted("");
    setCorrect("");
    fetchTopics();
  };

  const handleLinkLeetCode = async () => {
    if (!inputLcUsername) return alert("Please enter a username");
    try {
      await API.post("/users/link-leetcode", { leetcodeUsername: inputLcUsername }, { headers });
      setLeetCodeUsername(inputLcUsername);
      alert("LeetCode account linked successfully!");
    } catch (err) {
      console.error(err);
      alert("Failed to link LeetCode account");
    }
  };

  const handleLogout = () => {
    localStorage.removeItem("token");
    navigate("/");
  };

  const chartData = {
    labels: userTopics.map(t => t.topicName),
    datasets: [{
      label: "Accuracy",
      data: userTopics.map(t => t.accuracy),
      backgroundColor: 'rgba(54, 162, 235, 0.6)',
      borderColor: 'rgba(54, 162, 235, 1)',
      borderWidth: 1,
    }]
  };

  return (
    <div className="bg-light min-vh-100">
      {/* ⭐ Navbar */}
      <nav className="navbar navbar-expand-lg navbar-dark bg-dark mb-4 shadow-sm">
        <div className="container">
          <span className="navbar-brand mb-0 h1 fs-3 fw-bold">🚀 Tracker Dashboard</span>
          <div className="d-flex align-items-center">
            <span className="text-light me-3 fw-semibold">{msg}</span>
            <button className="btn btn-outline-light btn-sm fw-bold" onClick={handleLogout}>
              Logout
            </button>
          </div>
        </div>
      </nav>

      <div className="container">

        <div className="row mb-4">
          <div className="col-lg-4 mb-4 mb-lg-0">
            {/* ⭐ Add Topic */}
            <div className="card shadow-sm h-100 border-0 rounded-4">
              <div className="card-body p-4">
                <h4 className="card-title fw-bold mb-4 text-primary">➕ Add Topic</h4>

                <div className="mb-3">
                  <select
                    className="form-select form-control-lg bg-light"
                    value={topic}
                    onChange={e => setTopic(e.target.value)}
                  >
                    <option value="">Select Topic</option>
                    {striverTopics.map(t => (
                      <option key={t.name} value={t.name}>
                        {t.name}
                      </option>
                    ))}
                  </select>
                </div>

                <div className="mb-3">
                  <input
                    type="number"
                    className="form-control form-control-lg bg-light"
                    placeholder="Questions Attempted"
                    value={attempted}
                    onChange={e => setAttempted(e.target.value)}
                  />
                </div>

                <div className="mb-4">
                  <input
                    type="number"
                    className="form-control form-control-lg bg-light"
                    placeholder="Questions Correct"
                    value={correct}
                    onChange={e => setCorrect(e.target.value)}
                  />
                </div>

                <button className="btn btn-primary w-100 py-2 fw-bold" onClick={addTopic}>
                  Add Record
                </button>
              </div>
            </div>
          </div>

          <div className="col-lg-8">
            {/* ⭐ LeetCode Progress */}
            <div className="card shadow-sm h-100 border-0 rounded-4 bg-primary text-white">
              <div className="card-body p-4">
                <div className="d-flex justify-content-between align-items-center mb-4">
                  <h4 className="card-title fw-bold mb-0 text-warning">🏆 LeetCode Progress</h4>

                  {/* ⭐ Link Account UI */}
                  <div className="input-group" style={{ maxWidth: '300px' }}>
                    <input
                      type="text"
                      className="form-control form-control-sm border-0"
                      placeholder="LeetCode Username"
                      value={inputLcUsername}
                      onChange={(e) => setInputLcUsername(e.target.value)}
                    />
                    <button className="btn btn-warning btn-sm fw-bold px-3" onClick={handleLinkLeetCode}>
                      Link
                    </button>
                  </div>
                </div>

                {leetCodeUsername ? (
                  <div className="row g-3">
                    <div className="col-md-4">
                      <div className="p-3 bg-white bg-opacity-10 rounded-3 text-center">
                        <h5 className="mb-1 text-light opacity-75">Solved</h5>
                        <h3 className="mb-0 fw-bold">{(lc.easy || 0) + (lc.medium || 0) + (lc.hard || 0)}</h3>
                      </div>
                    </div>
                    <div className="col-md-8">
                      <div className="p-3 bg-white bg-opacity-10 rounded-3 h-100">
                        <div className="d-flex justify-content-between mb-2">
                          <span><span className="text-success fw-bold">Easy:</span> {lc.easy || 0}</span>
                          <span><span className="text-warning fw-bold">Medium:</span> {lc.medium || 0}</span>
                          <span><span className="text-danger fw-bold">Hard:</span> {lc.hard || 0}</span>
                        </div>
                        <hr className="my-2 border-light opacity-25" />
                        <div className="mb-1 text-truncate">
                          <small className="opacity-75 d-block">Topic Tags Count:</small>
                          <span className="fw-semibold" style={{ fontSize: '0.85rem' }}>
                            Advanced: {lc.advancedTopicsCount || 0} | Intermediate: {lc.intermediateTopicsCount || 0} | Fundamental: {lc.fundamentalTopicsCount || 0}
                          </span>
                        </div>
                        <div className="text-truncate">
                          <small className="opacity-75 d-block">Total Active Days:</small>
                          <span className="fw-semibold text-warning">{lc.totalActiveDays || 0}</span>
                        </div>
                      </div>
                    </div>
                  </div>
                ) : (
                  <div className="text-center py-5 bg-white bg-opacity-10 rounded-3">
                    <h5 className="mb-2 fw-semibold">No LeetCode Account Linked</h5>
                    <p className="mb-0 text-light opacity-75">Connect your account above to see your real-time stats.</p>
                  </div>
                )}
              </div>
            </div>
          </div>
        </div>

        <div className="row mb-5">
          <div className="col-12">
            {/* ⭐ Topic Table */}
            <div className="card shadow-sm border-0 rounded-4 overflow-hidden">
              <div className="card-header bg-white py-3 border-0">
                <h4 className="card-title fw-bold mb-0 text-dark">📊 Topic Progress</h4>
              </div>
              <div className="table-responsive">
                <table className="table table-hover table-borderless align-middle mb-0">
                  <thead className="table-light text-muted">
                    <tr>
                      <th className="ps-4 py-3">Topic</th>
                      <th className="py-3">Attempted</th>
                      <th className="py-3">Correct</th>
                      <th className="py-3">Accuracy</th>
                      <th className="pe-4 py-3">Status</th>
                    </tr>
                  </thead>
                  <tbody>
                    {userTopics.map(t => (
                      <tr key={t.id}>
                        <td className="ps-4 fw-medium py-3">{t.topicName}</td>
                        <td className="py-3">{t.attempted}</td>
                        <td className="py-3 text-success fw-semibold">{t.correct}</td>
                        <td className="py-3">
                          <div className="d-flex align-items-center">
                            <span className="me-2">{t.accuracy}%</span>
                            <div className="progress flex-grow-1" style={{ height: '6px' }}>
                              <div className={`progress - bar ${t.accuracy >= 70 ? 'bg-success' : t.accuracy >= 40 ? 'bg-warning' : 'bg-danger'} `} role="progressbar" style={{ width: `${t.accuracy}% ` }} aria-valuenow={t.accuracy} aria-valuemin="0" aria-valuemax="100"></div>
                            </div>
                          </div>
                        </td>
                        <td className="pe-4 py-3 border-start-0 text-center">
                          <span
                            onClick={() => {
                              const link = striverTopics.find(s => s.name === t.topicName)?.link;
                              if (link) window.open(link, "_blank");
                            }}
                            className={`badge rounded - pill px - 3 py - 2 text - decoration - none shadow - sm ${t.status === "Weak" ? "text-bg-danger" : t.status === "Medium" ? "text-bg-warning" : "text-bg-success"} `}
                            style={{ cursor: "pointer" }}
                            title={t.status === "Weak" ? "Click to view resources" : ""}
                          >
                            {t.status} {t.status === "Weak" && "↗"}
                          </span>
                        </td>
                      </tr>
                    ))}
                    {userTopics.length === 0 && (
                      <tr>
                        <td colSpan="5" className="text-center py-5 text-muted">No topics logged yet. Start adding your progress!</td>
                      </tr>
                    )}
                  </tbody>
                </table>
              </div>
            </div>
          </div>
        </div>

        <div className="row mb-5">
          <div className="col-12">
            {/* ⭐ Chart */}
            <div className="card shadow-sm border-0 rounded-4">
              <div className="card-body p-4">
                <h4 className="card-title fw-bold mb-4 text-dark">📈 Accuracy Trend</h4>
                <div style={{ height: '300px' }}>
                  <Bar
                    data={chartData}
                    options={{
                      responsive: true,
                      maintainAspectRatio: false,
                      plugins: {
                        legend: { display: false }
                      },
                      scales: {
                        y: {
                          beginAtZero: true,
                          max: 100,
                          title: { display: true, text: 'Accuracy %' }
                        }
                      }
                    }}
                  />
                </div>
              </div>
            </div>
          </div>
        </div>

      </div>
    </div>
  );
}