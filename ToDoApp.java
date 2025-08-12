import java.awt.*;
import javax.swing.*;

public class ToDoApp {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(ToDoApp::createAndShowGUI);
    }

    private static void createAndShowGUI() {
        JFrame frame = new JFrame("To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 500);
        frame.setLocationRelativeTo(null);

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> taskList = new JList<>(model);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scrollPane = new JScrollPane(taskList);

        JTextField taskField = new JTextField();
        JButton addButton = new JButton("Add");
        JButton deleteButton = new JButton("Delete");

        // Top panel (input + add)
        JPanel topPanel = new JPanel(new BorderLayout(5,5));
        topPanel.setBorder(BorderFactory.createEmptyBorder(8,8,8,8));
        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        // Bottom panel (delete)
        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottomPanel.add(deleteButton);

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        // Actions
        addButton.addActionListener(e -> {
            String text = taskField.getText().trim();
            if (!text.isEmpty()) {
                model.addElement(text);
                taskField.setText("");
                taskField.requestFocusInWindow();
            }
        });

        // Press Enter in text field to add
        taskField.addActionListener(e -> addButton.doClick());

        deleteButton.addActionListener(e -> {
            int idx = taskList.getSelectedIndex();
            if (idx != -1) {
                model.remove(idx);
            } else {
                JOptionPane.showMessageDialog(frame, "Select a task to delete.", "No selection", JOptionPane.WARNING_MESSAGE);
            }
        });

        frame.setVisible(true);
    }
}