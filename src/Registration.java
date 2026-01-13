import javax.swing.*;

public class Registration {
    public static void main(String[] args) {
        JFrame window = new JFrame("Форма");
        window.setSize(250, 150);
        window.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField nameInput = new JTextField(10);
        JTextField ageInput = new JTextField(5);
        JButton button = new JButton("Submit");
        JLabel result = new JLabel();

        JPanel panel = new JPanel();
        panel.add(new JLabel("Имя:"));
        panel.add(nameInput);
        panel.add(new JLabel("Возраст:"));
        panel.add(ageInput);
        panel.add(button);
        panel.add(result);

        button.addActionListener(e ->
                result.setText(nameInput.getText() + ", " + ageInput.getText()));

        window.add(panel);
        window.setVisible(true);
    }
}