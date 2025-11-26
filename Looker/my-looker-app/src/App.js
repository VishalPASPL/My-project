import logo from './logo.svg';
import './App.css';

function App() {
  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h1>Looker Report</h1>
      <iframe
        title="Looker Studio Report"
        width="600"
        height="450"
        src="https://lookerstudio.google.com/embed/reporting/2298a0e7-a41b-4902-9e18-ef9b4fbb3b48/page/xX81D"
        frameBorder="0"
        style={{ border: 0 }}
        allowFullScreen
        sandbox="allow-storage-access-by-user-activation allow-scripts allow-same-origin allow-popups allow-popups-to-escape-sandbox"
      ></iframe>
    </div>
  );
}

export default App;
