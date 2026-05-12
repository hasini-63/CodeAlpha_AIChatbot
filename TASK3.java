import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Random;

class AIChatBot extends JFrame {

    JTextArea chatArea;
    JTextField inputField;
    JButton sendButton;

    Random random = new Random();

    public AIChatBot() {

        setTitle("AI Chatbot");
        setSize(500, 600);
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        chatArea = new JTextArea();
        chatArea.setEditable(false);
        chatArea.setFont(new Font("Arial", Font.PLAIN, 16));
        chatArea.setLineWrap(true);
        chatArea.setWrapStyleWord(true);

        JScrollPane scrollPane = new JScrollPane(chatArea);

        inputField = new JTextField();
        inputField.setFont(new Font("Arial", Font.PLAIN, 16));

        sendButton = new JButton("Send");
        sendButton.setFont(new Font("Arial", Font.BOLD, 16));

        JPanel bottomPanel = new JPanel(new BorderLayout());

        bottomPanel.add(inputField, BorderLayout.CENTER);
        bottomPanel.add(sendButton, BorderLayout.EAST);

        add(scrollPane, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        chatArea.append("Bot: Hello! I am your AI Chatbot.\n");
        chatArea.append("Bot: Start chatting with me.\n\n");

        sendButton.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        inputField.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                sendMessage();
            }
        });

        setVisible(true);
    }

    public void sendMessage() {

        String userText = inputField.getText().trim();

        if (userText.equals("")) {
            return;
        }

        chatArea.append("You: " + userText + "\n");

        String response = getBotResponse(userText);

        chatArea.append("Bot: " + response + "\n\n");

        inputField.setText("");
    }

    public String getBotResponse(String message) {

        message = message.toLowerCase();

        if (message.contains("hello") || message.contains("hi")) {

            String replies[] = {
                    "Hello!",
                    "Hi there!",
                    "Hey!",
                    "Welcome!"
            };

            return replies[random.nextInt(replies.length)];
        }

        else if (message.contains("how are you")) {
            return "I am doing great!";
        }

        else if (message.contains("your name")) {
            return "My name is Java AI Chatbot.";
        }

        else if (message.contains("what is java")) {
            return "Java is a powerful object-oriented programming language.";
        }

        else if (message.contains("where is python widely used")) {
            return "Python is widely used in AI and machine learning.";
        }

        else if (message.contains("ai")) {
            return "Artificial Intelligence helps machines think like humans.";
        }

        else if (message.contains("time")) {
            return "Current time is: " + LocalTime.now().withNano(0);
        }

        else if (message.contains("date")) {
            return "Today's date is: " + LocalDate.now();
        }

        else if (message.contains("joke")) {
            return "Why do Java developers wear glasses? Because they cannot C#.";
        }

        else if (message.contains("bye")) {
            return "Goodbye! Have a nice day.";
        }

        else if (message.contains("thank")) {
            return "You're welcome!";
        }

        else {

            String unknown[] = {
                    "Sorry, I didn't understand that.",
                    "Can you ask something else?",
                    "I am still learning.",
                    "Interesting question.",
                    "Please explain more."
            };

            return unknown[random.nextInt(unknown.length)];
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                new AIChatBot();
            }
        });
    }
}