import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Model class - demonstrates MVC architecture concept
class TodoTask {
    private String task;
    private String dateTime;
    private boolean completed;
    
    public TodoTask(String task) {
        this.task = task;
        this.dateTime = LocalDateTime.now().format(DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm"));
        this.completed = false;
    }
    
    // Getters and setters
    public String getTask() { return task; }
    public void setTask(String task) { this.task = task; }
    public String getDateTime() { return dateTime; }
    public boolean isCompleted() { return completed; }
    public void setCompleted(boolean completed) { this.completed = completed; }
    
    @Override
    public String toString() {
        String status = completed ? "✅" : "⭕";
        return status + " " + task + " (" + dateTime + ")";
    }
}

// Main GUI class - demonstrates Swing components and event handling
public class TodoAppGUI extends JFrame implements ActionListener {
    
    // GUI Components - demonstrates various Swing components
    private JTextField taskInputField;
    private JButton addButton;
    private JButton deleteButton;
    private JButton completeButton;
    private JButton clearAllButton;
    private JList<TodoTask> taskList;
    private DefaultListModel<TodoTask> listModel;
    private JLabel statusLabel;
    private JPanel mainPanel;
    private JPanel inputPanel;
    private JPanel buttonPanel;
    private JScrollPane scrollPane; // Demonstrates scroll bar functionality
    
    // Data structure to store tasks
    private ArrayList<TodoTask> tasks;
    
    // Constructor - sets up the GUI
    public TodoAppGUI() {
        // Initialize data structure
        tasks = new ArrayList<>();
        
        // Set up the main frame
        setTitle("📝 Elevate Labs - ToDo App");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(600, 500);
        setLocationRelativeTo(null); // Center the window
        setResizable(true);
        
        // Initialize components
        initializeComponents();
        
        // Set up layouts - demonstrates layout managers
        setupLayouts();
        
        // Add components to frame
        setupFrame();
        
        // Set up event listeners - demonstrates event handling
        setupEventListeners();
        
        // Make frame visible
        setVisible(true);
        
        // Focus on input field for better UX
        taskInputField.requestFocusInWindow();
    }
    
    // Method to initialize all GUI components
    private void initializeComponents() {
        // Text field for task input
        taskInputField = new JTextField(20);
        taskInputField.setFont(new Font("Arial", Font.PLAIN, 14));
        taskInputField.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLoweredBevelBorder(),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        
        // Buttons - demonstrates JButton usage
        addButton = new JButton("➕ Add Task");
        deleteButton = new JButton("🗑️ Delete Task");
        completeButton = new JButton("✅ Mark Complete");
        clearAllButton = new JButton("🧹 Clear All");
        
        // Style buttons
        styleButton(addButton, new Color(76, 175, 80));
        styleButton(deleteButton, new Color(244, 67, 54));
        styleButton(completeButton, new Color(33, 150, 243));
        styleButton(clearAllButton, new Color(255, 152, 0));
        
        // List model and list - demonstrates JList usage
        listModel = new DefaultListModel<>();
        taskList = new JList<>(listModel);
        taskList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        taskList.setFont(new Font("Arial", Font.PLAIN, 13));
        taskList.setBorder(new EmptyBorder(10, 10, 10, 10));
        
        // Scroll pane - demonstrates how to add scroll bar in GUI
        scrollPane = new JScrollPane(taskList);
        scrollPane.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);
        scrollPane.setBorder(BorderFactory.createTitledBorder("📋 Your Tasks"));
        
        // Status label
        statusLabel = new JLabel("Welcome! Add your first task to get started.");
        statusLabel.setFont(new Font("Arial", Font.ITALIC, 12));
        statusLabel.setHorizontalAlignment(JLabel.CENTER);
        
        // Panels - demonstrates JPanel vs JFrame concept
        mainPanel = new JPanel();
        inputPanel = new JPanel();
        buttonPanel = new JPanel();
    }
    
    // Method to style buttons
    private void styleButton(JButton button, Color bgColor) {
        button.setBackground(bgColor);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setPreferredSize(new Dimension(140, 35));
    }
    
    // Method to set up layouts - demonstrates layout managers
    private void setupLayouts() {
        // Main panel uses BorderLayout
        mainPanel.setLayout(new BorderLayout(10, 10));
        mainPanel.setBorder(new EmptyBorder(15, 15, 15, 15));
        
        // Input panel uses FlowLayout
        inputPanel.setLayout(new FlowLayout(FlowLayout.CENTER, 10, 5));
        
        // Button panel uses GridLayout for even distribution
        buttonPanel.setLayout(new GridLayout(1, 4, 10, 0));
    }
    
    // Method to setup the main frame structure
    private void setupFrame() {
        // Add input field and add button to input panel
        inputPanel.add(new JLabel("📝 New Task:"));
        inputPanel.add(taskInputField);
        inputPanel.add(addButton);
        
        // Add all action buttons to button panel
        buttonPanel.add(deleteButton);
        buttonPanel.add(completeButton);
        buttonPanel.add(clearAllButton);
        
        // Add components to main panel using BorderLayout
        mainPanel.add(inputPanel, BorderLayout.NORTH);
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add status label at the bottom
        JPanel statusPanel = new JPanel(new FlowLayout());
        statusPanel.add(statusLabel);
        mainPanel.add(statusPanel, BorderLayout.PAGE_END);
        
        // Add main panel to frame
        add(mainPanel);
    }
    
    // Method to set up event listeners - demonstrates event handling
    private void setupEventListeners() {
        // Add ActionListener to buttons - demonstrates ActionListener
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        completeButton.addActionListener(this);
        clearAllButton.addActionListener(this);
        
        // Add KeyListener to text field for Enter key functionality
        taskInputField.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                if (e.getKeyCode() == KeyEvent.VK_ENTER) {
                    addTask(); // Add task when Enter is pressed
                }
            }
        });
        
        // Add ListSelectionListener to handle list selection
        taskList.addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                updateButtonStates();
            }
        });
        
        // Add MouseListener for double-click to complete task
        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if (e.getClickCount() == 2) {
                    toggleTaskCompletion();
                }
            }
        });
    }
    
    // Method to handle multiple events - demonstrates how to handle multiple events
    @Override
    public void actionPerformed(ActionEvent e) {
        // Get the source of the event
        Object source = e.getSource();
        
        // Handle different button clicks
        if (source == addButton) {
            addTask();
        } else if (source == deleteButton) {
            deleteTask();
        } else if (source == completeButton) {
            toggleTaskCompletion();
        } else if (source == clearAllButton) {
            clearAllTasks();
        }
    }
    
    // Method to add a new task
    private void addTask() {
        String taskText = taskInputField.getText().trim();
        
        // Validate input
        if (taskText.isEmpty()) {
            JOptionPane.showMessageDialog(this, 
                "Please enter a task!", 
                "Empty Task", 
                JOptionPane.WARNING_MESSAGE);
            taskInputField.requestFocus();
            return;
        }
        
        // Create new task and add to list
        TodoTask newTask = new TodoTask(taskText);
        tasks.add(newTask);
        listModel.addElement(newTask);
        
        // Clear input field
        taskInputField.setText("");
        taskInputField.requestFocus();
        
        // Update status
        updateStatus("Task added successfully! Total tasks: " + tasks.size());
        
        // Update button states
        updateButtonStates();
    }
    
    // Method to delete selected task
    private void deleteTask() {
        int selectedIndex = taskList.getSelectedIndex();
        
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a task to delete!",
                "No Selection",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Confirm deletion
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to delete this task?",
            "Confirm Deletion",
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            // Remove from both data structures
            tasks.remove(selectedIndex);
            listModel.removeElementAt(selectedIndex);
            
            // Update status
            updateStatus("Task deleted! Total tasks: " + tasks.size());
            
            // Update button states
            updateButtonStates();
        }
    }
    
    // Method to toggle task completion
    private void toggleTaskCompletion() {
        int selectedIndex = taskList.getSelectedIndex();
        
        if (selectedIndex == -1) {
            JOptionPane.showMessageDialog(this,
                "Please select a task to mark complete!",
                "No Selection",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Toggle completion status
        TodoTask selectedTask = tasks.get(selectedIndex);
        selectedTask.setCompleted(!selectedTask.isCompleted());
        
        // Update the list display
        listModel.setElementAt(selectedTask, selectedIndex);
        
        // Update status
        String action = selectedTask.isCompleted() ? "completed" : "marked as incomplete";
        updateStatus("Task " + action + "!");
        
        // Keep the same item selected
        taskList.setSelectedIndex(selectedIndex);
    }
    
    // Method to clear all tasks
    private void clearAllTasks() {
        if (tasks.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                "No tasks to clear!",
                "Empty List",
                JOptionPane.INFORMATION_MESSAGE);
            return;
        }
        
        // Confirm clearing all tasks
        int confirm = JOptionPane.showConfirmDialog(this,
            "Are you sure you want to clear all tasks?",
            "Confirm Clear All",
            JOptionPane.YES_NO_OPTION);
            
        if (confirm == JOptionPane.YES_OPTION) {
            // Clear both data structures
            tasks.clear();
            listModel.clear();
            
            // Update status
            updateStatus("All tasks cleared!");
            
            // Update button states
            updateButtonStates();
        }
    }
    
    // Method to update button states based on selection
    private void updateButtonStates() {
        boolean hasSelection = taskList.getSelectedIndex() != -1;
        boolean hasTasks = !tasks.isEmpty();
        
        deleteButton.setEnabled(hasSelection);
        completeButton.setEnabled(hasSelection);
        clearAllButton.setEnabled(hasTasks);
        
        // Update button text for complete/incomplete
        if (hasSelection) {
            TodoTask selectedTask = taskList.getSelectedValue();
            if (selectedTask.isCompleted()) {
                completeButton.setText("↩️ Mark Incomplete");
            } else {
                completeButton.setText("✅ Mark Complete");
            }
        } else {
            completeButton.setText("✅ Mark Complete");
        }
    }
    
    // Method to update status label
    private void updateStatus(String message) {
        statusLabel.setText(message);
        
        // Reset status after 3 seconds using Timer (Event Dispatch Thread concept)
        Timer timer = new Timer(3000, e -> {
            int completedTasks = (int) tasks.stream().filter(TodoTask::isCompleted).count();
            int totalTasks = tasks.size();
            
            if (totalTasks == 0) {
                statusLabel.setText("No tasks yet. Add some tasks to get organized!");
            } else {
                statusLabel.setText("Total: " + totalTasks + " tasks | Completed: " + completedTasks + " | Pending: " + (totalTasks - completedTasks));
            }
        });
        timer.setRepeats(false);
        timer.start();
    }
    
    // Main method to run the application
    public static void main(String[] args) {
        // Set system look and feel for better appearance
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeel());
        } catch (Exception e) {
            e.printStackTrace();
        }
        
        // Run GUI in Event Dispatch Thread - demonstrates EDT concept
        SwingUtilities.invokeLater(() -> {
            new TodoAppGUI();
        });
    }
}

// Additional utility class demonstrating separation of concerns
class TodoAppConstants {
    public static final String APP_TITLE = "📝 Elevate Labs - ToDo App";
    public static final Color PRIMARY_COLOR = new Color(76, 175, 80);
    public static final Color DANGER_COLOR = new Color(244, 67, 54);
    public static final Color INFO_COLOR = new Color(33, 150, 243);
    public static final Color WARNING_COLOR = new Color(255, 152, 0);
    
    // Private constructor to prevent instantiation
    private TodoAppConstants() {}
}
