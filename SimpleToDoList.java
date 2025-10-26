import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class SimpleToDoList {
    public static void main(String[] args) {
        // Create the main frame
        JFrame frame = new JFrame("Simple To-Do List");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);
        frame.setLayout(new BorderLayout());

        // Create components
        DefaultListModel<String> listModel = new DefaultListModel<>();
        JList<String> taskList = new JList<>(listModel);
        JTextField taskInput = new JTextField();
        JButton addButton = new JButton("Add");
        JButton removeButton = new JButton("Remove Selected");

        // Panel for buttons and text field
        JPanel panel = new JPanel();
        panel.setLayout(new BorderLayout());
        panel.add(taskInput, BorderLayout.CENTER);
        panel.add(addButton, BorderLayout.EAST);

        // Add components to frame
        frame.add(panel, BorderLayout.NORTH);
        frame.add(new JScrollPane(taskList), BorderLayout.CENTER);
        frame.add(removeButton, BorderLayout.SOUTH);

        // Add button action
        addButton.addActionListener(e -> {
            String task = taskInput.getText().trim();
            if (!task.isEmpty()) {
                listModel.addElement(task);
                taskInput.setText("");
            }
        });

        // Remove button action
        removeButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();
            if (selectedIndex != -1) {
                listModel.remove(selectedIndex);
            }
        });

        // Show the frame
        frame.setVisible(true);
    }
}
