import React from 'react';
import { YourGPT, useYourGPTChatbot } from "@yourgpt/widget-web-sdk/react";
import logo from './logo.svg';
import './App.css';

// Initialize YourGPT
YourGPT.init({
  widgetId: "your-widget-id",
  endpoint:"https://widget.yourgpt.ai?mobileWebView=true"
}).then(() => {
  console.log("YourGPT initialized");
}).catch((error) => {
  console.error("Error initializing YourGPT", error);
});

// ChatButton component with YourGPT integration

function App() {
  const chatbot = useYourGPTChatbot();
  return (
    <div className="App">
      <header className="App-header">
        <img src={logo} className="App-logo" alt="logo" />
        <p>
          Edit <code>src/App.tsx</code> and save to reload.
        </p>
        <a
          className="App-link"
          href="https://reactjs.org"
          target="_blank"
          rel="noopener noreferrer"
        >
          Learn React
        </a>
      </header>
    </div>
  );
}

export default App;
