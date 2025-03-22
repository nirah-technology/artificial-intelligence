package io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph;

import java.awt.BorderLayout;
import java.awt.Color;
import java.util.Collection;

import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import io.nirahtech.fragments.artificialintelligence.expertsystem.Rule;
import io.nirahtech.fragments.graphs.Graph;

public class Graphs {
    private Graphs() {

    }
    public static Graph<Rule> generateGraphOfRules(Collection<Rule> rules) {
        final RulesGraphGenerator generator = new RulesGraphGenerator();
        return generator.generate(rules);
    }

    public static String generateMermaidGraphOfRules(Collection<Rule> rules) {
        return MermaidGraphGenerator.generate(generateGraphOfRules(rules));
    }

    public static void displayMermaidGraphOfRules(Collection<Rule> rules) {
        SwingUtilities.invokeLater(() -> {
            final int COLOR = 50;
            JFrame frame = new JFrame("JMermaidViewer");
            frame.setSize(800, 600);
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setLayout(new BorderLayout());

            JMermaidViewer viewer = new JMermaidViewer();
            viewer.setBackground(new Color(COLOR, COLOR, COLOR));
            viewer.setMermaidDiagram(Graphs.generateMermaidGraphOfRules(rules));

            JScrollPane scrollPane = new JScrollPane(viewer);
            frame.add(scrollPane, BorderLayout.CENTER);
            frame.setVisible(true);
        });
    }

}
