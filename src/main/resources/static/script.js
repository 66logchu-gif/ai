document.addEventListener('DOMContentLoaded', () => {

    const tokenForm = document.getElementById('token-form');
    const chatForm = document.getElementById('chat-form');
    const documentForm = document.getElementById('document-form');

    // 1. Handle Token Submission
    tokenForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const token = document.getElementById('gemini-token').value;
        const statusEl = document.getElementById('token-status');

        try {
            const response = await fetch('/api/config/token', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ token })
            });
            const result = await response.json();
            statusEl.textContent = result.message || 'Token saved!';
        } catch (error) {
            statusEl.textContent = 'Error saving token.';
        }
    });

    // 2. Handle Chat Submission
    chatForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const input = document.getElementById('chat-input');
        const message = input.value;
        const messagesContainer = document.getElementById('chat-messages');

        appendMessage(message, 'user', messagesContainer);
        input.value = '';

        try {
            const response = await fetch('/api/chat', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ message })
            });
            const result = await response.json();
            appendMessage(result.message, 'bot', messagesContainer);
        } catch (error) {
            appendMessage('Error: Could not connect to the server.', 'bot', messagesContainer);
        }
    });

    // 3. Handle Document Submission
    documentForm.addEventListener('submit', async (e) => {
        e.preventDefault();
        const markdownText = document.getElementById('markdown-input').value;
        const targetLanguage = document.getElementById('target-language').value;
        const outputEl = document.getElementById('document-output');

        outputEl.textContent = 'Processing...';

        try {
            const response = await fetch('/api/document/process', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ markdownText, targetLanguage })
            });
            const result = await response.json();
            outputEl.textContent = result.processedText;
        } catch (error) {
            outputEl.textContent = 'Error processing document.';
        }
    });

    function appendMessage(text, sender, container) {
        const messageEl = document.createElement('div');
        messageEl.className = `${sender}-message`;
        messageEl.textContent = text;
        container.appendChild(messageEl);
        container.scrollTop = container.scrollHeight;
    }
});
