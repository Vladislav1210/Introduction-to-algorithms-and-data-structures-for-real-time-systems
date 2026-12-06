package ru.mirea.block5.lab22.task02;

import javax.swing.*;
import java.awt.*;
import ru.mirea.block5.lab22.task01.RpnCalculator;

public class Main {
    static class CalculatorView extends JFrame {
        final JTextField input = new JTextField("2 3 +", 24);
        final JLabel result = new JLabel("Результат:");
        final JButton calculate = new JButton("Вычислить");
        CalculatorView() {
            super("RPN-калькулятор");
            setLayout(new FlowLayout());
            add(input); add(calculate); add(result);
            setDefaultCloseOperation(EXIT_ON_CLOSE);
            pack(); setLocationRelativeTo(null);
        }
    }
    static class CalculatorController {
        CalculatorController(RpnCalculator model, CalculatorView view) {
            view.calculate.addActionListener(e -> {
                try { view.result.setText("Результат: " + model.evaluate(view.input.getText())); }
                catch (RuntimeException ex) { view.result.setText(ex.getMessage()); }
                view.pack();
            });
        }
    }
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            CalculatorView view = new CalculatorView();
            new CalculatorController(new RpnCalculator(), view);
            view.setVisible(true);
        });
    }
}
