import YukthiLogo from "./components/YukthiLogo";
import "./index.css";

function App() {
  return (
    <div className="min-h-screen bg-gray-950 flex flex-col items-center justify-center gap-16 p-8">
      <YukthiLogo variant="full" size="large" />
      <div className="flex flex-wrap gap-12 items-center justify-center">
        <YukthiLogo variant="full" size="medium" />
        <YukthiLogo variant="icon" size="medium" />
        <YukthiLogo variant="wordmark" size="medium" />
      </div>
      <div className="flex flex-wrap gap-8 items-center justify-center">
        <YukthiLogo variant="full" size="small" theme="light" />
        <YukthiLogo variant="icon" size="small" theme="light" />
      </div>
      <div className="bg-white rounded-3xl p-12 flex flex-wrap gap-12 items-center justify-center">
        <YukthiLogo variant="full" size="medium" theme="light" />
        <YukthiLogo variant="icon" size="medium" theme="light" />
      </div>
    </div>
  );
}

export default App;
