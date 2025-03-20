package io.nirahtech.fragments.artificialintelligence.expertsystem;

import java.awt.BasicStroke;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
import java.awt.Stroke;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.event.MouseMotionAdapter;
import java.awt.geom.AffineTransform;
import java.awt.geom.Path2D;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.SwingUtilities;

import io.nirahtech.fragments.artificialintelligence.expertsystem.utils.graph.Graphs;

public class JMermaidViewer extends JPanel {

    private static final long serialVersionUID = 1L;
    private static final int NODE_WIDTH = 150;
    private static final int NODE_HEIGHT = 40;
    private static final int HORIZONTAL_GAP = 100;
    private static final int VERTICAL_GAP = 60;
    private static final int PADDING = 20;
    private static final int ARROW_SIZE = 10;
    private static final int COLOR = 50;

    public static void main(String[] args) throws IOException {
        final List<Rule> rules = new ArrayList<>();
        Files.readAllLines(new File("src/test/resources/original.rulex").toPath()).forEach(line -> {
            rules.add(Rule.parseRuleAsHumanFormat(line));
        });

        SwingUtilities.invokeLater(() -> {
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

    private List<Node> nodes = new ArrayList<>();
    private List<Edge> edges = new ArrayList<>();
    private Map<String, Style> nodeClasses = new HashMap<>();
    private Map<String, Style> nodeStyles = new HashMap<>();
    private Map<Integer, List<Node>> levels = new HashMap<>();
    private boolean initialized = false;
    private int maxWidth = 0;
    private int maxHeight = 0;

    private Node selectedNode = null;
    private int dragOffsetX = 0;
    private int dragOffsetY = 0;

    public JMermaidViewer() {
        setBackground(Color.WHITE);
        initializeMouseListeners();
    }

    public void setMermaidDiagram(String mermaidCode) {
        nodes.clear();
        edges.clear();
        nodeClasses.clear();
        nodeStyles.clear();
        levels.clear();
        initialized = false;

        parseMermaidDiagram(mermaidCode);
        layoutGraph();
        makeAllNodesMovable(); // Add this line
        calculateSize();
        initialized = true;
        repaint();
    }

    private void makeAllNodesMovable() {
        // This detaches nodes from the strict level-based layout
        for (Node node : nodes) {
            // Already positioned by layoutGraph, but now free to move
        }
    }

    private Node findNodeAt(int x, int y) {
        // Apply centering offset if necessary
        int xOffset = Math.max(0, (getWidth() - maxWidth) / 2);
        int yOffset = Math.max(0, (getHeight() - maxHeight) / 2);

        x -= xOffset;
        y -= yOffset;

        // Check each node
        for (Node node : nodes) {
            if (x >= node.x && x <= node.x + NODE_WIDTH &&
                    y >= node.y && y <= node.y + NODE_HEIGHT) {
                return node;
            }
        }
        return null;
    }

    private void initializeMouseListeners() {
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));

        addMouseListener(new MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                // Find if a node was clicked
                selectedNode = findNodeAt(e.getX(), e.getY());
                if (selectedNode != null) {
                    // Calculate the offset from the mouse to the node's top-left corner
                    dragOffsetX = e.getX() - selectedNode.x;
                    dragOffsetY = e.getY() - selectedNode.y;
                    setCursor(Cursor.getPredefinedCursor(Cursor.MOVE_CURSOR));
                }
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                selectedNode = null;
                setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
            }
        });
        addMouseMotionListener(new MouseMotionAdapter() {
          
            // @Override
            public void mouseDragged(MouseEvent e) {
                if (selectedNode != null) {
                    // Update node position based on mouse movement
                    int newX = e.getX() - dragOffsetX;
                    int newY = e.getY() - dragOffsetY;

                    // Optional: Add boundary checks
                    newX = Math.max(0, newX);
                    newY = Math.max(0, newY);

                    selectedNode.x = newX;
                    selectedNode.y = newY;

                    // Update maxWidth and maxHeight if necessary
                    updateSize();

                    // Repaint to show the updated positions
                    repaint();
                }
            }

            // @Override
            public void mouseMoved(MouseEvent e) {
                // Change cursor if over a node
                if (findNodeAt(e.getX(), e.getY()) != null) {
                    setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
                } else {
                    setCursor(Cursor.getDefaultCursor());
                }
            }  
        });
    }

    private void updateSize() {
        int newMaxWidth = 0;
        int newMaxHeight = 0;

        for (Node node : nodes) {
            int nodeRight = node.x + NODE_WIDTH;
            int nodeBottom = node.y + NODE_HEIGHT;

            if (nodeRight > newMaxWidth) {
                newMaxWidth = nodeRight;
            }

            if (nodeBottom > newMaxHeight) {
                newMaxHeight = nodeBottom;
            }
        }

        maxWidth = newMaxWidth + PADDING;
        maxHeight = newMaxHeight + PADDING;

        setPreferredSize(new Dimension(maxWidth, maxHeight));
        revalidate();
    }

    private void parseMermaidDiagram(String mermaidCode) {
        String[] lines = mermaidCode.split("\\n");
        Map<String, Node> nodeMap = new HashMap<>();

        // First pass: Collect nodes
        for (String line : lines) {
            line = line.trim();

            // Skip empty lines or directive lines
            if (line.isEmpty() || line.startsWith("graph") || line.startsWith("classDef")) {
                continue;
            }

            // Process edge definitions
            if (line.contains("-->")) {
                String[] parts = line.split("-->");
                String sourceName = parts[0].trim();
                String targetPart = parts[1].trim();
                String targetName = targetPart;

                // Extract node IDs and labels
                Pattern nodePattern = Pattern.compile("([A-Za-z0-9_-]+)(?:\\[([^\\]]+)\\])?");

                Matcher sourceMatcher = nodePattern.matcher(sourceName);
                if (sourceMatcher.find()) {
                    String nodeId = sourceMatcher.group(1);
                    String nodeLabel = sourceMatcher.groupCount() > 1 && sourceMatcher.group(2) != null
                            ? sourceMatcher.group(2)
                            : nodeId;
                    nodeMap.computeIfAbsent(nodeId, id -> new Node(id, nodeLabel, 0, 0));
                }

                // Handle edge label
                String edgeLabel = "";
                if (targetPart.contains("|")) {
                    Pattern edgeLabelPattern = Pattern.compile("\\|\\s*\"([^\"]+)\"\\s*\\|");
                    Matcher edgeLabelMatcher = edgeLabelPattern.matcher(targetPart);
                    if (edgeLabelMatcher.find()) {
                        edgeLabel = edgeLabelMatcher.group(1);
                    }

                    // Extract target after the edge label
                    int lastPipeIndex = targetPart.lastIndexOf("|");
                    if (lastPipeIndex != -1) {
                        targetName = targetPart.substring(lastPipeIndex + 1).trim();
                    }
                }

                Matcher targetMatcher = nodePattern.matcher(targetName);
                if (targetMatcher.find()) {
                    String nodeId = targetMatcher.group(1);
                    String nodeLabel = targetMatcher.groupCount() > 1 && targetMatcher.group(2) != null
                            ? targetMatcher.group(2)
                            : nodeId;
                    nodeMap.computeIfAbsent(nodeId, id -> new Node(id, nodeLabel, 0, 0));

                    // Create edge
                    String sourceId = sourceMatcher.group(1);
                    Node sourceNode = nodeMap.get(sourceId);
                    Node targetNode = nodeMap.get(nodeId);

                    if (sourceNode != null && targetNode != null) {
                        edges.add(new Edge(sourceNode, targetNode, edgeLabel));
                    }
                }
            }
        }

        // Second pass: Process class definitions
        for (String line : lines) {
            line = line.trim();

            if (line.startsWith("classDef")) {
                Pattern classDefPattern = Pattern.compile("classDef\\s+([\\w]+)\\s+(.+)");
                Matcher matcher = classDefPattern.matcher(line);

                if (matcher.find()) {
                    String className = matcher.group(1);
                    String styleStr = matcher.group(2);
                    Style style = parseStyle(styleStr);
                    nodeClasses.put(className, style);
                }
            } else if (line.startsWith("class")) {
                Pattern classAssignPattern = Pattern.compile("class\\s+([\\w]+)\\s+([\\w]+)");
                Matcher matcher = classAssignPattern.matcher(line);

                if (matcher.find()) {
                    String nodeId = matcher.group(1);
                    String className = matcher.group(2);

                    // Find the node and assign the class
                    Node node = nodeMap.get(nodeId);
                    if (node != null) {
                        node.className = className;
                    }
                }
            }
        }

        nodes.addAll(nodeMap.values());
    }

    private Style parseStyle(String styleStr) {
        Style style = new Style();

        // Parse fill color
        Pattern fillPattern = Pattern.compile("fill:(#[0-9a-fA-F]{6})");
        Matcher fillMatcher = fillPattern.matcher(styleStr);
        if (fillMatcher.find()) {
            style.fillColor = Color.decode(fillMatcher.group(1));
        }

        // Parse stroke color
        Pattern strokePattern = Pattern.compile("stroke:(#[0-9a-fA-F]{6})");
        Matcher strokeMatcher = strokePattern.matcher(styleStr);
        if (strokeMatcher.find()) {
            style.strokeColor = Color.decode(strokeMatcher.group(1));
        }

        return style;
    }

    private void layoutGraph() {
        // Assign levels to nodes based on topological sort
        Map<Node, Integer> nodeLevel = new HashMap<>();
        Map<Node, List<Node>> parents = new HashMap<>();

        // Initialize parents map
        for (Node node : nodes) {
            parents.put(node, new ArrayList<>());
        }

        // Populate parents map
        for (Edge edge : edges) {
            parents.get(edge.end).add(edge.start);
        }

        // Assign levels
        List<Node> queue = new ArrayList<>();

        // Find roots (nodes with no incoming edges)
        for (Node node : nodes) {
            boolean isRoot = true;
            for (Edge edge : edges) {
                if (edge.end == node) {
                    isRoot = false;
                    break;
                }
            }
            if (isRoot) {
                nodeLevel.put(node, 0);
                queue.add(node);
                levels.computeIfAbsent(0, k -> new ArrayList<>()).add(node);
            }
        }

        // Process queue
        while (!queue.isEmpty()) {
            Node current = queue.remove(0);
            int currentLevel = nodeLevel.get(current);

            // Find all children
            List<Node> children = new ArrayList<>();
            for (Edge edge : edges) {
                if (edge.start == current && !nodeLevel.containsKey(edge.end)) {
                    children.add(edge.end);
                }
            }

            for (Node child : children) {
                // Ensure all parents are processed
                boolean allParentsProcessed = true;
                for (Node parent : parents.get(child)) {
                    if (!nodeLevel.containsKey(parent)) {
                        allParentsProcessed = false;
                        break;
                    }
                }

                if (allParentsProcessed) {
                    int childLevel = currentLevel + 1;
                    nodeLevel.put(child, childLevel);
                    queue.add(child);
                    levels.computeIfAbsent(childLevel, k -> new ArrayList<>()).add(child);
                }
            }
        }

        // Handle cycles if any nodes are not assigned levels
        for (Node node : nodes) {
            if (!nodeLevel.containsKey(node)) {
                int level = 0;
                nodeLevel.put(node, level);
                levels.computeIfAbsent(level, k -> new ArrayList<>()).add(node);
            }
        }

        // Position nodes
        int maxLevel = levels.keySet().stream().max(Integer::compareTo).orElse(0);

        for (int level = 0; level <= maxLevel; level++) {
            List<Node> levelNodes = levels.get(level);
            if (levelNodes != null) {
                int x = PADDING;
                int y = PADDING + (level * (NODE_HEIGHT + VERTICAL_GAP));

                for (Node node : levelNodes) {
                    node.x = x;
                    node.y = y;
                    x += NODE_WIDTH + HORIZONTAL_GAP;
                }
            }
        }
    }

    private void calculateSize() {
        maxWidth = 0;
        maxHeight = 0;

        for (Node node : nodes) {
            int nodeRight = node.x + NODE_WIDTH;
            int nodeBottom = node.y + NODE_HEIGHT;

            if (nodeRight > maxWidth) {
                maxWidth = nodeRight;
            }

            if (nodeBottom > maxHeight) {
                maxHeight = nodeBottom;
            }
        }

        maxWidth += PADDING;
        maxHeight += PADDING;

        setPreferredSize(new Dimension(maxWidth, maxHeight));
    }

    private void centerDiagram(Graphics2D g2) {
        // Calculate the offset to center the diagram
        int viewportWidth = getWidth();
        int viewportHeight = getHeight();

        int xOffset = Math.max(0, (viewportWidth - maxWidth) / 2);
        int yOffset = Math.max(0, (viewportHeight - maxHeight) / 2);

        // Apply the offset
        g2.translate(xOffset, yOffset);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (!initialized)
            return;

        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
        g2.setRenderingHint(RenderingHints.KEY_TEXT_ANTIALIASING, RenderingHints.VALUE_TEXT_ANTIALIAS_ON);

        // Center diagram
        centerDiagram(g2);

        // Draw edges first
        drawEdges(g2);

        // Then draw nodes
        drawNodes(g2);
    }

    private void drawEdges(Graphics2D g2) {
        Stroke defaultStroke = g2.getStroke();
        Stroke edgeStroke = new BasicStroke(1.5f);
        g2.setStroke(edgeStroke);

        for (Edge edge : edges) {
            Point start = new Point(edge.start.x + NODE_WIDTH / 2, edge.start.y + NODE_HEIGHT);
            Point end = new Point(edge.end.x + NODE_WIDTH / 2, edge.end.y);

            // Draw edge line
            g2.setColor(Color.BLACK);

            // Create a path for the line with control points for curve
            Path2D path = new Path2D.Double();
            path.moveTo(start.x, start.y);

            // Simple straight line for nodes at different levels
            path.lineTo(end.x, end.y);

            g2.draw(path);

            // Draw the arrow head
            drawArrowHead(g2, end.x, end.y, Math.PI / 2);

            // Draw edge label if present
            if (edge.label != null && !edge.label.isEmpty()) {
                g2.setColor(Color.BLACK);
                g2.setFont(new Font("SansSerif", Font.PLAIN, 12));

                // Calculate midpoint of the edge
                int midX = (start.x + end.x) / 2;
                int midY = (start.y + end.y) / 2;

                // Get text dimensions
                FontMetrics fm = g2.getFontMetrics();
                int textWidth = fm.stringWidth(edge.label);
                int textHeight = fm.getHeight();

                // Draw background for label
                g2.setColor(Color.WHITE);
                g2.fillRect(midX - textWidth / 2 - 5, midY - textHeight / 2, textWidth + 10, textHeight);

                // Draw label text
                g2.setColor(Color.BLACK);
                g2.drawString(edge.label, midX - textWidth / 2, midY + fm.getAscent() / 2);
            }
        }

        g2.setStroke(defaultStroke);
    }

    private void drawArrowHead(Graphics2D g2, int x, int y, double angle) {
        AffineTransform old = g2.getTransform();
        g2.translate(x, y);
        g2.rotate(angle);

        Path2D.Double path = new Path2D.Double();
        path.moveTo(0, 0);
        path.lineTo(-ARROW_SIZE, -ARROW_SIZE);
        path.lineTo(ARROW_SIZE, -ARROW_SIZE);
        path.closePath();

        g2.fill(path);
        g2.setTransform(old);
    }

    private void drawNodes(Graphics2D g2) {
        g2.setFont(new Font("SansSerif", Font.PLAIN, 12));
        FontMetrics fm = g2.getFontMetrics();

        for (Node node : nodes) {
            // Apply style based on class
            Style style = null;
            if (node.className != null && nodeClasses.containsKey(node.className)) {
                style = nodeClasses.get(node.className);
            }

            // Node background
            if (style != null && style.fillColor != null) {
                g2.setColor(style.fillColor);
            } else {
                g2.setColor(Color.LIGHT_GRAY);
            }
            g2.fillRect(node.x, node.y, NODE_WIDTH, NODE_HEIGHT);

            // Node border
            if (style != null && style.strokeColor != null) {
                g2.setColor(style.strokeColor);
            } else {
                g2.setColor(Color.BLACK);
            }
            g2.drawRect(node.x, node.y, NODE_WIDTH, NODE_HEIGHT);

            // Node label
            g2.setColor(Color.BLACK);
            String label = node.label;
            int labelWidth = fm.stringWidth(label);

            // Truncate label if too long
            if (labelWidth > NODE_WIDTH - 10) {
                int charWidth = labelWidth / label.length();
                int maxChars = (NODE_WIDTH - 20) / charWidth;
                label = label.substring(0, maxChars - 3) + "...";
                labelWidth = fm.stringWidth(label);
            }

            int x = node.x + (NODE_WIDTH - labelWidth) / 2;
            int y = node.y + NODE_HEIGHT / 2 + fm.getAscent() / 2;
            g2.drawString(label, x, y);
        }
    }

    static class Node {
        String id;
        String label;
        int x, y;
        String className;

        Node(String id, String label, int x, int y) {
            this.id = id;
            this.label = label;
            this.x = x;
            this.y = y;
        }
    }

    private static class Edge {
        Node start, end;
        String label;

        Edge(Node start, Node end, String label) {
            this.start = start;
            this.end = end;
            this.label = label;
        }
    }

    private static class Style {
        Color fillColor;
        Color strokeColor;
    }
}