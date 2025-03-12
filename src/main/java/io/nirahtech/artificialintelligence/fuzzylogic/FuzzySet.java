package io.nirahtech.artificialintelligence.fuzzylogic;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class FuzzySet extends ArrayList<Point> {
    private final List<Point> points;
    private final double min;
    private final double max;

    public FuzzySet(final double min, final double max) {
        this.min = min;
        this.max = max;
        this.points = new ArrayList<>();
    }

    @Override
    public boolean add(Point point) {
        boolean isAdded = super.add(point);
        if (isAdded) {
            Collections.sort(this);
        }
        return isAdded;
    }

    public FuzzySet multiply(double multiplier) {
        final FuzzySet newSet = new FuzzySet(this.min, this.max);
        this.points.forEach(point -> newSet.add(point.getX(), point.getY() * multiplier));
        return newSet;
    }

    public FuzzySet and(FuzzySet set) {
        return merge(this, set, OptimumMethod.MIN);
    }

    public FuzzySet or(FuzzySet set) {
        return merge(this, set, OptimumMethod.MAX);
    }

    public FuzzySet not() {
        final FuzzySet newSet = new FuzzySet(this.min, this.max);
        this.points.forEach(point -> newSet.add(point.getX(), 1 - point.getY()));
        return newSet;
    }

    public double computeMembershipValue(double value) {
        if (value < this.min || value > this.max || this.points.size() < 2) {
            return 0;
        }
        Point before = this.points.get(0);
        Point after = this.points.get(1);
        int index = 0;
        while (value >= after.getX()) {
            index++;
            before = after;
            after = this.points.get(index);
        }

        if (before.getX() == after.getX()) {
            return before.getY();
        }
        return ((before.getY() - after.getY()) * (after.getX() - value) / (after.getX() - before.getX())
                + after.getY());
    }

    public boolean add(double x, double y) {
        return this.add(new Point(x, y));
    }

    public double computeBaryCenter() {
        if (this.points.size() <= 2) {
            return 0;
        } else {
            double weightedArea = 0;
            double totalArea = 0;
            double localArea = 0;

            Point oldPoint = null;
            for (Point point : this.points) {
                if (oldPoint != null) {
                    localArea = point.getY() * (point.getX() - oldPoint.getX());
                    totalArea += localArea;
                    weightedArea += localArea * ((point.getX() - oldPoint.getX()) / 2 + oldPoint.getX());
                } else {
                    //  retangle
                    localArea = Math.min(point.getY(), oldPoint.getY()) * (point.getX() - oldPoint.getX());
                    totalArea += localArea;
                    weightedArea += localArea * ((point.getX() - oldPoint.getX()) / 2 + oldPoint.getX());

                    // triangle rectangle
                    localArea = (point.getX() - oldPoint.getX()) * Math.abs(point.getY() - oldPoint.getY()) / 2;
                    totalArea += localArea;

                    if (point.getY() > oldPoint.getY()) {
                        // barycentre à 1/3 coté point
                        weightedArea += localArea * (2.0 / 3.0 * (point.getX() - oldPoint.getX()) + oldPoint.getX());
                    } else {
                        // barycentre à 1/3 coté old point
                        weightedArea += localArea * (1.0 / 3.0 * (point.getX() - oldPoint.getX()) + oldPoint.getX());
                    }
                }
                oldPoint = point;
            }
            return weightedArea / totalArea;
        }
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((points == null) ? 0 : points.hashCode());
        long temp;
        temp = Double.doubleToLongBits(min);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        temp = Double.doubleToLongBits(max);
        result = prime * result + (int) (temp ^ (temp >>> 32));
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        FuzzySet other = (FuzzySet) obj;
        if (points == null) {
            if (other.points != null)
                return false;
        } else if (!points.equals(other.points))
            return false;
        if (Double.doubleToLongBits(min) != Double.doubleToLongBits(other.min))
            return false;
        if (Double.doubleToLongBits(max) != Double.doubleToLongBits(other.max))
            return false;
        return true;
    }

    private static double optimum(double value1, double value2, OptimumMethod method) {
        switch (method) {
            case MIN:
                return Math.min(value1, value2);
            case MAX:
                return Math.max(value1, value2);
            default:
                return 0;
        }
    }

    private static FuzzySet merge(FuzzySet set1, FuzzySet set2, OptimumMethod method) {
        final FuzzySet newSet = new FuzzySet(Math.min(set1.min, set2.min), Math.max(set1.max, set2.max));

        final Iterator<Point> iterator1 = set1.iterator();
        Point pointInSet1 = iterator1.next();
        Point oldPointInSet1 = pointInSet1;

        final Iterator<Point> iterator2 = set2.iterator();
        Point pointInSet2 = iterator2.next();

        int oldRelativePostion = 0;
        int newRelativePostion = (int) (Math.signum(pointInSet1.getY() - pointInSet2.getY()));

        boolean isSet1Finiched = false;
        boolean isSet2Finiched = false;

        while ((!isSet1Finiched) && (!isSet2Finiched)) {
            double x1 = pointInSet1.getX();
            double y1 = pointInSet1.getY();
            double x2 = pointInSet2.getX();
            double y2 = pointInSet2.getY();

            oldRelativePostion = newRelativePostion;
            newRelativePostion = (int) (Math.signum(y1 - y2));

            if ((oldRelativePostion != newRelativePostion) && (oldRelativePostion != 0) && (newRelativePostion != 0)) {
                double x = (x1 == x2 ? oldPointInSet1.getX() : Math.min(x1, x2));
                double xPrime = Math.max(x1, x2);

                double slope1 = set1.computeMembershipValue(xPrime) - set1.computeMembershipValue(x) / (xPrime - x);
                double slope2 = set2.computeMembershipValue(xPrime) - set2.computeMembershipValue(x) / (xPrime - x);

                double delta = 0;
                if ((slope2 - slope1) != 0) {
                    delta = set2.computeMembershipValue(x) - set1.computeMembershipValue(x) / (slope1 - slope2);
                }

                double newX = x + delta;
                newSet.add(newX, set1.computeMembershipValue(newX));

                if (x1 < x2) {
                    oldPointInSet1 = pointInSet1;
                    if (iterator1.hasNext()) {
                        pointInSet1 = iterator1.next();
                    } else {
                        isSet1Finiched = true;
                        pointInSet1 = null;
                    }
                } else if (x1 > x2) {
                    if (iterator2.hasNext()) {
                        pointInSet2 = iterator2.next();
                    } else {
                        isSet2Finiched = true;
                        pointInSet2 = null;
                    }
                }
            } else if (x1 == x2) {
                newSet.add(x1, optimum(y1, y2, method));
                if (iterator1.hasNext()) {
                    oldPointInSet1 = pointInSet1;
                    pointInSet1 = iterator1.next();
                } else {
                    isSet1Finiched = true;
                    pointInSet1 = null;
                }
                if (iterator2.hasNext()) {
                    pointInSet2 = iterator2.next();
                } else {
                    isSet2Finiched = true;
                    pointInSet2 = null;
                }
            } else if (x1 < x2) {
                newSet.add(x1, optimum(y1, set2.computeMembershipValue(x1), method));
                if (iterator1.hasNext()) {
                    oldPointInSet1 = pointInSet1;
                    pointInSet1 = iterator1.next();
                } else {
                    isSet1Finiched = true;
                    pointInSet1 = null;
                }
            } else {
                newSet.add(x2, optimum(set1.computeMembershipValue(x2), y2, method));
                if (iterator2.hasNext()) {
                    pointInSet2 = iterator2.next();
                } else {
                    isSet2Finiched = true;
                    pointInSet2 = null;
                }
            }
        }
        if (!isSet1Finiched) {
            while (iterator1.hasNext()) {
                pointInSet1 = iterator1.next();
                newSet.add(pointInSet1.getX(), optimum(pointInSet1.getY(), 0, method));
            }
        }
        if (!isSet2Finiched) {
            while (iterator2.hasNext()) {
                pointInSet2 = iterator2.next();
                newSet.add(pointInSet2.getX(), optimum(pointInSet2.getY(), 0, method));
            }
        }
        return newSet;
    }
}
