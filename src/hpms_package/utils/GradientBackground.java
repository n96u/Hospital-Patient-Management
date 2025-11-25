package hpms_package.utils;

import javax.swing.*;
import java.awt.*;
import java.awt.geom.Point2D;

/**
 * A JPanel component that displays a customizable gradient background.
 */
public class GradientBackground extends JPanel {

	private Color startColor;
	private Color endColor;
	private Color[] middleColors; // Array to support multiple middle colors
	private GradientDirection direction;

	/**
	 * Enum for gradient direction options
	 */
	public enum GradientDirection {
		HORIZONTAL, VERTICAL, DIAGONAL_DOWN, DIAGONAL_UP, RADIAL, CUSTOM // For custom start/end points
	}

	/**
	 * Enum for gradient position points
	 */
	public enum GradientPosition {
		TOP_LEFT, TOP_CENTER, TOP_RIGHT, CENTER_LEFT, CENTER, CENTER_RIGHT, BOTTOM_LEFT, BOTTOM_CENTER, BOTTOM_RIGHT
	}

	private GradientPosition customStart;
	private GradientPosition customEnd;

	/**
	 * Constructor with default gradient (blue to purple, vertical)
	 */
	public GradientBackground() {
		this(new Color(66, 135, 245), new Color(138, 43, 226), GradientDirection.VERTICAL);
	}

	/**
	 * Constructor with custom colors and direction startColor The starting color of
	 * the gradient endColor The ending color of the gradient direction The
	 * direction of the gradient
	 */
	public GradientBackground(Color startColor, Color endColor, GradientDirection direction) {
		this.startColor = startColor;
		this.endColor = endColor;
		this.direction = direction;
		this.middleColors = null;
	}

	/**
	 * Constructor with start, middle, and end colors startColor The starting color
	 * of the gradient middleColor The middle color of the gradient endColor The
	 * ending color of the gradient direction The direction of the gradient
	 */
	public GradientBackground(Color startColor, Color middleColor, Color endColor, GradientDirection direction) {
		this.startColor = startColor;
		this.endColor = endColor;
		this.middleColors = new Color[] { middleColor };
		this.direction = direction;
	}

	/**
	 * Constructor with multiple colors (start + multiple middle colors + end)
	 * startColor The starting color of the gradient middleColors Array of middle
	 * colors endColor The ending color of the gradient direction The direction of
	 * the gradient
	 */
	public GradientBackground(Color startColor, Color[] middleColors, Color endColor, GradientDirection direction) {
		this.startColor = startColor;
		this.endColor = endColor;
		this.middleColors = middleColors;
		this.direction = direction;
	}

	/**
	 * Constructor with custom start and end positions startColor The starting color
	 * of the gradient endColor The ending color of the gradient startPos The
	 * starting position of the gradient endPos The ending position of the gradient
	 */
	public GradientBackground(Color startColor, Color endColor, GradientPosition startPos, GradientPosition endPos) {
		this.startColor = startColor;
		this.endColor = endColor;
		this.direction = GradientDirection.CUSTOM;
		this.customStart = startPos;
		this.customEnd = endPos;
		this.middleColors = null;
	}

	/**
	 * Constructor with custom positions and middle color startColor The starting
	 * color of the gradient middleColor The middle color of the gradient endColor
	 * The ending color of the gradient startPos The starting position of the
	 * gradient endPos The ending position of the gradient
	 */
	public GradientBackground(Color startColor, Color middleColor, Color endColor, GradientPosition startPos,
			GradientPosition endPos) {
		this.startColor = startColor;
		this.endColor = endColor;
		this.middleColors = new Color[] { middleColor };
		this.direction = GradientDirection.CUSTOM;
		this.customStart = startPos;
		this.customEnd = endPos;
	}

	@Override
	protected void paintComponent(Graphics g) {
		super.paintComponent(g);
		Graphics2D g2d = (Graphics2D) g;
		g2d.setRenderingHint(RenderingHints.KEY_RENDERING, RenderingHints.VALUE_RENDER_QUALITY);

		int width = getWidth();
		int height = getHeight();

		// If we have middle colors, use LinearGradientPaint for multi-stop gradient
		if (middleColors != null && middleColors.length > 0) {
			paintMultiColorGradient(g2d, width, height);
			return;
		}

		GradientPaint gradientPaint;

		switch (direction) {
		case HORIZONTAL:
			gradientPaint = new GradientPaint(0, 0, startColor, width, 0, endColor);
			break;
		case VERTICAL:
			gradientPaint = new GradientPaint(0, 0, startColor, 0, height, endColor);
			break;
		case DIAGONAL_DOWN:
			gradientPaint = new GradientPaint(0, 0, startColor, width, height, endColor);
			break;
		case DIAGONAL_UP:
			gradientPaint = new GradientPaint(0, height, startColor, width, 0, endColor);
			break;
		case RADIAL:
			Point2D center = new Point2D.Float(width / 2f, height / 2f);
			float radius = Math.max(width, height) / 2f;
			RadialGradientPaint radialPaint = new RadialGradientPaint(center, radius, new float[] { 0f, 1f },
					new Color[] { startColor, endColor });
			g2d.setPaint(radialPaint);
			g2d.fillRect(0, 0, width, height);
			return;
		case CUSTOM:
			Point2D startPoint = getPositionPoint(customStart, width, height);
			Point2D endPoint = getPositionPoint(customEnd, width, height);
			gradientPaint = new GradientPaint(startPoint, startColor, endPoint, endColor);
			break;
		default:
			gradientPaint = new GradientPaint(0, 0, startColor, 0, height, endColor);
		}

		g2d.setPaint(gradientPaint);
		g2d.fillRect(0, 0, width, height);
	}

	/**
	 * Paint gradient with multiple color stops
	 */
	private void paintMultiColorGradient(Graphics2D g2d, int width, int height) {
		// Build colors array: start + middle colors + end
		int totalColors = 2 + middleColors.length;
		Color[] colors = new Color[totalColors];
		colors[0] = startColor;
		System.arraycopy(middleColors, 0, colors, 1, middleColors.length);
		colors[totalColors - 1] = endColor;

		// Build fractions array (evenly distributed)
		float[] fractions = new float[totalColors];
		for (int i = 0; i < totalColors; i++) {
			fractions[i] = (float) i / (totalColors - 1);
		}

		Point2D start, end;

		switch (direction) {
		case HORIZONTAL:
			start = new Point2D.Float(0, 0);
			end = new Point2D.Float(width, 0);
			break;
		case VERTICAL:
			start = new Point2D.Float(0, 0);
			end = new Point2D.Float(0, height);
			break;
		case DIAGONAL_DOWN:
			start = new Point2D.Float(0, 0);
			end = new Point2D.Float(width, height);
			break;
		case DIAGONAL_UP:
			start = new Point2D.Float(0, height);
			end = new Point2D.Float(width, 0);
			break;
		case CUSTOM:
			start = getPositionPoint(customStart, width, height);
			end = getPositionPoint(customEnd, width, height);
			break;
		default:
			start = new Point2D.Float(0, 0);
			end = new Point2D.Float(0, height);
		}

		LinearGradientPaint gradient = new LinearGradientPaint(start, end, fractions, colors);
		g2d.setPaint(gradient);
		g2d.fillRect(0, 0, width, height);
	}

	/**
	 * Helper method to get pixel coordinates for a gradient position
	 */
	private Point2D getPositionPoint(GradientPosition position, int width, int height) {
		switch (position) {
		case TOP_LEFT:
			return new Point2D.Float(0, 0);
		case TOP_CENTER:
			return new Point2D.Float(width / 2f, 0);
		case TOP_RIGHT:
			return new Point2D.Float(width, 0);
		case CENTER_LEFT:
			return new Point2D.Float(0, height / 2f);
		case CENTER:
			return new Point2D.Float(width / 2f, height / 2f);
		case CENTER_RIGHT:
			return new Point2D.Float(width, height / 2f);
		case BOTTOM_LEFT:
			return new Point2D.Float(0, height);
		case BOTTOM_CENTER:
			return new Point2D.Float(width / 2f, height);
		case BOTTOM_RIGHT:
			return new Point2D.Float(width, height);
		default:
			return new Point2D.Float(0, 0);
		}
	}

	// Getters and setters
	public void setStartColor(Color startColor) {
		this.startColor = startColor;
		repaint();
	}

	public void setEndColor(Color endColor) {
		this.endColor = endColor;
		repaint();
	}

	public void setDirection(GradientDirection direction) {
		this.direction = direction;
		repaint();
	}

	public Color getStartColor() {
		return startColor;
	}

	public Color getEndColor() {
		return endColor;
	}

	public GradientDirection getDirection() {
		return direction;
	}
}