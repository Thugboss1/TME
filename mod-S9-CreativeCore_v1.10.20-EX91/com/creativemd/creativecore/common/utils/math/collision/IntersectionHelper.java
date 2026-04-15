// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.collision;

import java.util.Arrays;
import java.util.ArrayList;
import java.util.List;
import javax.vecmath.Vector2d;

public class IntersectionHelper
{
    public static final int EDGE_T_0 = 2;
    public static final int EDGE_S_1 = 4;
    public static final int EDGE_T_1 = 6;
    public static final int EDGE_S_0 = 8;
    public static final int EDGE_EDGE_OFFSET = 2;
    public static final int CORNER_CORNER_OFFSET = 2;
    public static final int CORNER_EDGE_OFFSET = 1;
    public static final Vector2d V00;
    public static final Vector2d V01;
    public static final Vector2d V10;
    public static final Vector2d V11;
    public static final Vector2d[] VXX;
    public static final int VXX_STEP_SIZE = 2;
    public static final int NONE = 0;
    
    public static List<Vector2d> getIntersectionShape(final Vector2d[] corners) {
        List<Vector2d> result = new ArrayList<Vector2d>(8);
        Vector2d prev = corners[corners.length - 1];
        Vector2d cur = null;
        int cornerCount = 0;
        int lastIntersectingEdge = 0;
        int firstCornerCount = 0;
        final FF ff = new FF();
        for (int ci = 0; ci < corners.length; ++ci) {
            cur = corners[ci];
            ff.reset();
            if ((prev.x < 0.0 && cur.x < 0.0) || (prev.x > 1.0 && cur.x > 1.0) || (prev.y < 0.0 && cur.y < 0.0) || (prev.y > 1.0 && cur.y > 1.0)) {
                cornerCount += getCornerCount(lastIntersectingEdge, 0, ff, prev, cur);
                if (result.isEmpty()) {
                    firstCornerCount = cornerCount;
                }
                prev = cur;
            }
            else {
                final List<Integer> intersections = new ArrayList<Integer>(2);
                final List<Vector2d> postfix = new ArrayList<Vector2d>(2);
                if (prev.x < 0.0 || prev.x > 1.0) {
                    if (prev.y < 0.0 || prev.y > 1.0) {
                        double angleCorner = angle(prev, getClosestNormalCorner(prev));
                        final double angleCurrent = angle(prev, cur);
                        if (angleCorner > angleCurrent) {
                            if (0.0 > cur.x || cur.x > 1.0 || cur.y != ((prev.y >= 0.0) ? 1 : 0)) {
                                intersections.add((prev.y < 0.0) ? 8 : 4);
                            }
                        }
                        else if (angleCorner < angleCurrent) {
                            if (0.0 > cur.y || cur.y > 1.0 || cur.x != ((prev.x >= 0.0) ? 1 : 0)) {
                                intersections.add((prev.x < 0.0) ? 2 : 6);
                            }
                        }
                        else {
                            postfix.add(getClosestNormalCorner(prev));
                        }
                        if (cur.x < 0.0 || cur.x > 1.0 || cur.y < 0.0 || cur.y > 1.0) {
                            angleCorner = angle(prev, getOpositeClosestNormalCorner(prev));
                            if (angleCorner > angleCurrent) {
                                if (0.0 > cur.y || cur.y > 1.0 || cur.x != ((prev.x < 0.0) ? 1 : 0)) {
                                    intersections.add((prev.x < 0.0) ? 6 : 2);
                                }
                            }
                            else if (angleCorner < angleCurrent) {
                                if (0.0 > cur.x || cur.x > 1.0 || cur.y != ((prev.y < 0.0) ? 1 : 0)) {
                                    intersections.add((prev.y < 0.0) ? 4 : 8);
                                }
                            }
                            else {
                                postfix.add(getOpositeClosestNormalCorner(prev));
                            }
                        }
                    }
                    else if ((prev.y == 0.0 && cur.y == 0.0) || (prev.y == 1.0 && cur.y == 1.0)) {
                        if ((0.0 > prev.x || prev.x > 1.0 || 0.0 > prev.y || prev.y > 1.0) && (prev.x >= 0.0 || cur.x != 0.0) && (prev.x <= 1.0 || cur.x != 1.0)) {
                            postfix.add(getClosestNormalCorner(prev));
                        }
                        if ((0.0 > cur.x || cur.x > 1.0 || 0.0 > cur.y || cur.y > 1.0) && (cur.x >= 0.0 || prev.x != 0.0) && (cur.x <= 1.0 || prev.x != 1.0)) {
                            postfix.add(getClosestNormalCorner(cur));
                        }
                    }
                    else if ((prev.x < 0.0 && cur.x != 0.0) || (prev.x > 1.0 && cur.x != 1.0)) {
                        intersections.add((prev.x < 0.0) ? 2 : 6);
                        if (cur.x < 0.0 || cur.x > 1.0) {
                            if (0.0 <= cur.y && cur.y <= 1.0 && cur.x != ((prev.x < 0.0) ? 1 : 0)) {
                                intersections.add((cur.x < 0.0) ? 2 : 6);
                            }
                            else {
                                final double angleCorner = angle(prev, getClosestNormalCorner(cur));
                                final double angleCurrent = angle(prev, cur);
                                if (angleCorner > angleCurrent) {
                                    intersections.add((prev.x < 0.0) ? 6 : 2);
                                }
                                else if (angleCorner < angleCurrent) {
                                    intersections.add((cur.y < 0.0) ? 8 : 4);
                                }
                                else {
                                    postfix.add(getClosestNormalCorner(cur));
                                }
                            }
                        }
                        else if (cur.y < 0.0 || cur.y > 1.0) {
                            intersections.add((cur.y < 0.0) ? 8 : 4);
                        }
                    }
                }
                else if ((prev.x == 0.0 && cur.x == 0.0) || (prev.x == 1.0 && cur.x == 1.0) || (prev.y == 0.0 && cur.y == 0.0) || (prev.y == 1.0 && cur.y == 1.0)) {
                    if ((prev.x >= 0.0 || cur.x != 0.0) && (prev.x <= 1.0 || cur.x != 1.0) && (prev.y >= 0.0 || cur.y != 0.0) && (prev.y <= 1.0 || cur.y != 1.0)) {
                        if ((0.0 > prev.x || prev.x > 1.0 || 0.0 > prev.y || prev.y > 1.0) && (prev.x >= 0.0 || cur.x != 0.0) && (prev.x <= 1.0 || cur.x != 1.0) && (prev.y >= 0.0 || cur.y != 0.0) && (prev.y <= 1.0 || cur.y != 1.0)) {
                            postfix.add(getClosestNormalCorner(prev));
                        }
                        if ((0.0 > cur.x || cur.x > 1.0 || 0.0 > cur.y || cur.y > 1.0) && (cur.x >= 0.0 || prev.x != 0.0) && (cur.x <= 1.0 || prev.x != 1.0) && (cur.y >= 0.0 || prev.y != 0.0) && (cur.y <= 1.0 || prev.y != 1.0)) {
                            postfix.add(getClosestNormalCorner(cur));
                        }
                    }
                }
                else if (prev.y < 0.0 || prev.y > 1.0) {
                    if ((prev.y >= 0.0 || cur.y != 0.0) && (prev.y <= 1.0 || cur.y != 1.0)) {
                        intersections.add((prev.y < 0.0) ? 8 : 4);
                        if (cur.x < 0.0 || cur.x > 1.0) {
                            if (0.0 <= cur.y && cur.y <= 1.0) {
                                intersections.add((cur.x < 0.0) ? 2 : 6);
                            }
                            else {
                                final double angleCorner = angle(prev, getClosestNormalCorner(cur));
                                final double angleCurrent = angle(prev, cur);
                                if (angleCorner > angleCurrent) {
                                    intersections.add((cur.x < 0.0) ? 2 : 6);
                                }
                                else if (angleCorner < angleCurrent) {
                                    intersections.add((prev.y < 0.0) ? 4 : 8);
                                }
                                else {
                                    postfix.add(getClosestNormalCorner(cur));
                                }
                            }
                        }
                        else if (cur.y < 0.0 || cur.y > 1.0) {
                            intersections.add((cur.y < 0.0) ? 8 : 4);
                        }
                    }
                }
                else if ((cur.x >= 0.0 || prev.x != 0.0) && (cur.x <= 1.0 || prev.x != 1.0) && (cur.y >= 0.0 || prev.y != 0.0) && (cur.y <= 1.0 || prev.y != 1.0)) {
                    if (cur.x < 0.0 || cur.x > 1.0) {
                        if (cur.y < 0.0 || cur.y > 1.0) {
                            final double angleCorner = angle(prev, getClosestNormalCorner(cur));
                            final double angleCurrent = angle(prev, cur);
                            if (angleCorner > angleCurrent) {
                                intersections.add((cur.x < 0.0) ? 2 : 6);
                            }
                            else if (angleCorner < angleCurrent) {
                                intersections.add((cur.y < 0.0) ? 8 : 4);
                            }
                            else {
                                postfix.add(getClosestNormalCorner(cur));
                            }
                        }
                        else {
                            intersections.add((cur.x < 0.0) ? 2 : 6);
                        }
                    }
                    else if (cur.y < 0.0 || cur.y > 1.0) {
                        intersections.add((cur.y < 0.0) ? 8 : 4);
                    }
                }
                for (int i = 0; i < intersections.size(); ++i) {
                    switch (intersections.get(i)) {
                        case 8: {
                            if (ff.fs == null) {
                                ff.fs = getSFormulaFrom(prev, cur);
                            }
                            if (isBetween(0.0, 1.0, (ff.fs != null) ? ff.fs.y : prev.x)) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(lastIntersectingEdge, 8, ff, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(result, lastIntersectingEdge, 8, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add((ff.fs != null) ? new Vector2d(ff.fs.y, 0.0) : new Vector2d(prev.x, 0.0));
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                        case 4: {
                            if (ff.fs == null) {
                                ff.fs = getSFormulaFrom(prev, cur);
                            }
                            if (isBetween(0.0, 1.0, (ff.fs != null) ? (ff.fs.x + ff.fs.y) : prev.x)) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(lastIntersectingEdge, 4, ff, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(result, lastIntersectingEdge, 4, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add((ff.fs != null) ? new Vector2d(ff.fs.x + ff.fs.y, 1.0) : new Vector2d(prev.x, 1.0));
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                        case 2: {
                            if (ff.ft == null) {
                                ff.ft = getTFormulaFrom(prev, cur);
                            }
                            if (isBetween(0.0, 1.0, (ff.ft != null) ? ff.ft.y : prev.y)) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(lastIntersectingEdge, 2, ff, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(result, lastIntersectingEdge, 2, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add((ff.ft != null) ? new Vector2d(0.0, ff.ft.y) : new Vector2d(0.0, prev.y));
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                        case 6: {
                            if (ff.ft == null) {
                                ff.ft = getTFormulaFrom(prev, cur);
                            }
                            if (isBetween(0.0, 1.0, (ff.ft != null) ? (ff.ft.x + ff.ft.y) : prev.y)) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(lastIntersectingEdge, 6, ff, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(result, lastIntersectingEdge, 6, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add((ff.ft != null) ? new Vector2d(1.0, ff.ft.x + ff.ft.y) : new Vector2d(1.0, prev.y));
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                    }
                }
                if (!postfix.isEmpty()) {
                    if (lastIntersectingEdge != 0) {
                        if (lastIntersectingEdge != 0) {
                            cornerCount += getCornerCount(lastIntersectingEdge, getEdgeFrom(result.isEmpty() ? postfix.get(0) : result.get(result.size() - 1)), ff, prev, cur);
                            if (cornerCount != 0) {
                                addNormalCorners(result, lastIntersectingEdge, getEdgeFrom(postfix.get(0)), cornerCount);
                            }
                        }
                        cornerCount = 0;
                        lastIntersectingEdge = 0;
                    }
                    for (int i = 0; i < postfix.size(); ++i) {
                        result.add(postfix.get(i));
                    }
                }
                if (0.0 <= cur.x && cur.x <= 1.0 && 0.0 <= cur.y && cur.y <= 1.0) {
                    if (lastIntersectingEdge != 0) {
                        if (cur.x == 0.0 || cur.x == 1.0 || cur.y == 0.0 || cur.y == 1.0) {
                            cornerCount += getCornerCount(lastIntersectingEdge, getEdgeFrom(cur), ff, prev, cur);
                        }
                        else {
                            cornerCount += getCornerCount(lastIntersectingEdge, getEdgeFrom(result.isEmpty() ? cur : result.get(result.size() - 1)), ff, prev, cur);
                        }
                        if (cornerCount != 0 && lastIntersectingEdge != 0) {
                            addNormalCorners(result, lastIntersectingEdge, getEdgeFrom(cur), cornerCount);
                        }
                        cornerCount = 0;
                        lastIntersectingEdge = 0;
                    }
                    result.add(cur);
                }
                else {
                    if (lastIntersectingEdge == 0) {
                        lastIntersectingEdge = getEdgeFrom(result.isEmpty() ? prev : result.get(result.size() - 1));
                    }
                    cornerCount += getCornerCount(lastIntersectingEdge, 0, ff, prev, cur);
                    if (result.isEmpty()) {
                        firstCornerCount = cornerCount;
                    }
                }
                prev = cur;
            }
        }
        if (firstCornerCount + cornerCount != 0) {
            if (!result.isEmpty()) {
                if (lastIntersectingEdge != 0) {
                    addNormalCorners(result, lastIntersectingEdge, getEdgeFrom(result.get(0)), firstCornerCount + cornerCount);
                }
            }
            else {
                result = Arrays.asList(IntersectionHelper.VXX);
            }
        }
        return result;
    }
    
    public static int getCornerCount(final int lastIntersectingEdge, final int currentIntersectingEdge, final FF ff, final Vector2d prev, final Vector2d cur) {
        if (prev.x < 0.0) {
            if (prev.y < 0.0) {
                if (cur.x > 1.0) {
                    if (cur.y > 1.0) {
                        if (ff.ft == null) {
                            ff.ft = getTFormulaFrom(prev, cur);
                        }
                        return (ff.ft.y < 0.0) ? -4 : 4;
                    }
                    if (cur.y < 0.0) {
                        return -2;
                    }
                    return -3;
                }
                else if (cur.x >= 0.0) {
                    if (cur.y < 0.0) {
                        return -1;
                    }
                    if (cur.y > 1.0) {
                        return 3;
                    }
                    if (currentIntersectingEdge == 2) {
                        return 2;
                    }
                    if (currentIntersectingEdge == 2) {
                        return 1;
                    }
                    if (currentIntersectingEdge == 1) {
                        return 0;
                    }
                    if (currentIntersectingEdge == 8) {
                        return -1;
                    }
                    if (currentIntersectingEdge == 7) {
                        return -2;
                    }
                }
                else {
                    if (cur.y >= 1.0) {
                        return 2;
                    }
                    if (cur.y > 0.0) {
                        return 1;
                    }
                    return 0;
                }
            }
            else if (prev.y > 1.0) {
                if (cur.x > 1.0) {
                    if (cur.y < 0.0) {
                        if (ff.ft == null) {
                            ff.ft = getTFormulaFrom(prev, cur);
                        }
                        return (ff.ft.y < 0.0) ? -4 : 4;
                    }
                    if (cur.y > 1.0) {
                        return 2;
                    }
                    return 3;
                }
                else if (cur.x >= 0.0) {
                    if (cur.y < 0.0) {
                        return -3;
                    }
                    if (cur.y > 1.0) {
                        return 1;
                    }
                    if (currentIntersectingEdge == 1) {
                        return -2;
                    }
                    if (currentIntersectingEdge == 2) {
                        return -1;
                    }
                    if (currentIntersectingEdge == 3) {
                        return 0;
                    }
                    if (currentIntersectingEdge == 4) {
                        return 1;
                    }
                    if (currentIntersectingEdge == 5) {
                        return 2;
                    }
                }
                else {
                    if (cur.y <= 0.0) {
                        return -2;
                    }
                    if (cur.y < 1.0) {
                        return -1;
                    }
                    return 0;
                }
            }
            else if (cur.x > 1.0) {
                if (cur.y < 0.0) {
                    return -3;
                }
                return 3;
            }
            else if (cur.x >= 0.0) {
                if (cur.y < 0.0) {
                    return -2;
                }
                if (cur.y > 1.0) {
                    return 2;
                }
                if (currentIntersectingEdge == 1) {
                    return -1;
                }
                if (currentIntersectingEdge == 2) {
                    return 0;
                }
                if (currentIntersectingEdge == 3) {
                    return 1;
                }
            }
            else {
                if (cur.y < 0.0) {
                    return -1;
                }
                if (cur.y > 1.0) {
                    return 1;
                }
                return 0;
            }
        }
        else if (prev.x > 1.0) {
            if (prev.y < 0.0) {
                if (cur.x < 0.0) {
                    if (cur.y > 1.0) {
                        if (ff.ft == null) {
                            ff.ft = getTFormulaFrom(prev, cur);
                        }
                        return (ff.ft.y > 1.0) ? -4 : 4;
                    }
                    if (cur.y < 0.0) {
                        return 2;
                    }
                    return 3;
                }
                else if (cur.x <= 1.0) {
                    if (cur.y < 0.0) {
                        return 1;
                    }
                    if (cur.y > 1.0) {
                        return -3;
                    }
                    if (currentIntersectingEdge == 5) {
                        return -2;
                    }
                    if (currentIntersectingEdge == 6) {
                        return -1;
                    }
                    if (currentIntersectingEdge == 7) {
                        return 0;
                    }
                    if (currentIntersectingEdge == 8) {
                        return 1;
                    }
                    if (currentIntersectingEdge == 0) {
                        return 2;
                    }
                }
                else {
                    if (cur.y > 1.0) {
                        return -2;
                    }
                    if (cur.y >= 0.0) {
                        return -1;
                    }
                    return 0;
                }
            }
            else if (prev.y > 1.0) {
                if (cur.x < 0.0) {
                    if (cur.y < 0.0) {
                        if (ff.ft == null) {
                            ff.ft = getTFormulaFrom(prev, cur);
                        }
                        return (ff.ft.y > 1.0) ? -4 : 4;
                    }
                    if (cur.y > 1.0) {
                        return -2;
                    }
                    return -3;
                }
                else if (cur.x <= 1.0) {
                    if (cur.y < 0.0) {
                        return 3;
                    }
                    if (cur.y > 1.0) {
                        return -1;
                    }
                    if (currentIntersectingEdge == 3) {
                        return -2;
                    }
                    if (currentIntersectingEdge == 4) {
                        return -1;
                    }
                    if (currentIntersectingEdge == 5) {
                        return 0;
                    }
                    if (currentIntersectingEdge == 6) {
                        return 1;
                    }
                    if (currentIntersectingEdge == 7) {
                        return 2;
                    }
                }
                else {
                    if (cur.y < 0.0) {
                        return 2;
                    }
                    if (cur.y <= 1.0) {
                        return 1;
                    }
                    return 0;
                }
            }
            else if (cur.x < 0.0) {
                if (cur.y < 0.0) {
                    return 3;
                }
                if (cur.y > 1.0) {
                    return -3;
                }
            }
            else if (cur.x <= 1.0) {
                if (cur.y < 0.0) {
                    return 2;
                }
                if (cur.y > 1.0) {
                    return -2;
                }
                if (currentIntersectingEdge == 5) {
                    return -1;
                }
                if (currentIntersectingEdge == 7) {
                    return 1;
                }
                if (currentIntersectingEdge == 6) {
                    return 0;
                }
            }
            else {
                if (cur.y > 1.0) {
                    return -1;
                }
                if (cur.y < 0.0) {
                    return 1;
                }
                return 0;
            }
        }
        else if (prev.y < 0.0) {
            if (cur.x < 0.0) {
                if (cur.y < 0.0) {
                    return 1;
                }
                if (cur.y > 1.0) {
                    return 3;
                }
                return 2;
            }
            else if (cur.x > 1.0) {
                if (cur.y < 0.0) {
                    return -1;
                }
                if (cur.y > 1.0) {
                    return -3;
                }
                return -2;
            }
            else {
                if (currentIntersectingEdge == 7) {
                    return -1;
                }
                if (currentIntersectingEdge == 8) {
                    return 0;
                }
                if (currentIntersectingEdge == 1) {
                    return 1;
                }
            }
        }
        else if (prev.y > 1.0) {
            if (cur.x < 0.0) {
                if (cur.y < 0.0) {
                    return -3;
                }
                if (cur.y > 1.0) {
                    return -1;
                }
                return -2;
            }
            else if (cur.x > 1.0) {
                if (cur.y < 0.0) {
                    return 3;
                }
                if (cur.y > 1.0) {
                    return 1;
                }
                return 2;
            }
            else {
                if (currentIntersectingEdge == 3) {
                    return -1;
                }
                if (currentIntersectingEdge == 4) {
                    return 0;
                }
                if (currentIntersectingEdge == 5) {
                    return 1;
                }
            }
        }
        else {
            switch (lastIntersectingEdge) {
                case 7: {
                    if (cur.x < 0.0) {
                        return 2;
                    }
                    if (cur.x <= 1.0) {
                        return 1;
                    }
                    if (cur.y > 1.0) {
                        return -2;
                    }
                    if (cur.y >= 0.0) {
                        return -1;
                    }
                    return 0;
                }
                case 8: {
                    if (cur.x < 0.0) {
                        return 1;
                    }
                    if (cur.x > 1.0) {
                        return -1;
                    }
                    return 0;
                }
                case 3: {
                    if (cur.x > 1.0) {
                        return 2;
                    }
                    if (cur.x >= 0.0) {
                        return 1;
                    }
                    if (cur.y < 0.0) {
                        return -2;
                    }
                    if (cur.y <= 1.0) {
                        return -1;
                    }
                    return 0;
                }
                case 4: {
                    if (cur.x < 0.0) {
                        return -1;
                    }
                    if (cur.x > 1.0) {
                        return 1;
                    }
                    return 0;
                }
                case 1: {
                    if (cur.y > 1.0) {
                        return 2;
                    }
                    if (cur.y >= 0.0) {
                        return 1;
                    }
                    if (cur.x > 1.0) {
                        return -2;
                    }
                    if (cur.x >= 0.0) {
                        return -1;
                    }
                    return 0;
                }
                case 2: {
                    if (cur.y < 0.0) {
                        return -1;
                    }
                    if (cur.y > 1.0) {
                        return 1;
                    }
                    return 0;
                }
                case 5: {
                    if (cur.y < 0.0) {
                        return 2;
                    }
                    if (cur.y <= 1.0) {
                        return 1;
                    }
                    if (cur.x < 0.0) {
                        return -2;
                    }
                    if (cur.x <= 1.0) {
                        return -1;
                    }
                    return 0;
                }
                case 6: {
                    if (cur.y < 0.0) {
                        return 1;
                    }
                    if (cur.y > 1.0) {
                        return -1;
                    }
                    return 0;
                }
            }
        }
        return 0;
    }
    
    public static void addNormalCorners(final List<Vector2d> result, int lastIntersectingEdge, int currentIntersectingEdge, final int cornerCount) {
        if (cornerCount > 0) {
            if (lastIntersectingEdge % 2 == 1) {
                if (currentIntersectingEdge - lastIntersectingEdge == 2) {
                    return;
                }
                ++lastIntersectingEdge;
            }
            if (currentIntersectingEdge % 2 == 1) {
                --currentIntersectingEdge;
            }
            if (currentIntersectingEdge < lastIntersectingEdge) {
                currentIntersectingEdge += 2 * IntersectionHelper.VXX.length;
            }
            for (int i = lastIntersectingEdge; i < currentIntersectingEdge; i += 2) {
                result.add(IntersectionHelper.VXX[(int)(Math.floor(i / 2) % IntersectionHelper.VXX.length)]);
            }
        }
        else if (cornerCount < 0) {
            if (lastIntersectingEdge % 2 == 1) {
                if (currentIntersectingEdge - lastIntersectingEdge == -2) {
                    return;
                }
                --lastIntersectingEdge;
            }
            if (currentIntersectingEdge % 2 == 1) {
                ++currentIntersectingEdge;
            }
            if (lastIntersectingEdge < currentIntersectingEdge) {
                lastIntersectingEdge += 2 * IntersectionHelper.VXX.length;
            }
            int i = lastIntersectingEdge;
            while (true) {
                i -= 2;
                if (i <= currentIntersectingEdge) {
                    break;
                }
                result.add(IntersectionHelper.VXX[(int)(Math.floor(i / 2) % IntersectionHelper.VXX.length)]);
            }
        }
    }
    
    public static int getEdgeFrom(final Vector2d vec) {
        if (vec.x == 0.0) {
            if (vec.y == 0.0) {
                return 1;
            }
            if (vec.y == 1.0) {
                return 3;
            }
            return 2;
        }
        else if (vec.x == 1.0) {
            if (vec.y == 0.0) {
                return 7;
            }
            if (vec.y == 1.0) {
                return 5;
            }
            return 6;
        }
        else if (vec.y == 0.0) {
            if (vec.x == 0.0) {
                return 9;
            }
            if (vec.x == 1.0) {
                return 7;
            }
            return 8;
        }
        else {
            if (vec.y != 1.0) {
                return 0;
            }
            if (vec.x == 0.0) {
                return 3;
            }
            if (vec.x == 1.0) {
                return 5;
            }
            return 4;
        }
    }
    
    public static int getNonantsEdgeFrom(final Vector2d vec) {
        if (vec.x <= 0.0) {
            if (vec.y <= 0.0) {
                return 1;
            }
            if (vec.y >= 1.0) {
                return 3;
            }
            return 2;
        }
        else if (vec.x >= 1.0) {
            if (vec.y <= 0.0) {
                return 7;
            }
            if (vec.y >= 1.0) {
                return 5;
            }
            return 6;
        }
        else if (vec.y <= 0.0) {
            if (vec.x <= 0.0) {
                return 9;
            }
            if (vec.x >= 1.0) {
                return 7;
            }
            return 8;
        }
        else {
            if (vec.y < 1.0) {
                return 0;
            }
            if (vec.x <= 0.0) {
                return 3;
            }
            if (vec.x >= 1.0) {
                return 5;
            }
            return 4;
        }
    }
    
    public static Vector2d getClosestNormalCorner(final Vector2d vec) {
        if (vec.x < 0.5) {
            if (vec.y < 0.5) {
                return IntersectionHelper.V00;
            }
            return IntersectionHelper.V01;
        }
        else {
            if (vec.y < 0.5) {
                return IntersectionHelper.V10;
            }
            return IntersectionHelper.V11;
        }
    }
    
    public static Vector2d getOpositeClosestNormalCorner(final Vector2d vec) {
        if (vec.x < 0.5) {
            if (vec.y < 0.5) {
                return IntersectionHelper.V11;
            }
            return IntersectionHelper.V10;
        }
        else {
            if (vec.y < 0.5) {
                return IntersectionHelper.V01;
            }
            return IntersectionHelper.V00;
        }
    }
    
    public static boolean isBetween(final double min, final double max, final double vec) {
        return min <= vec && vec <= max;
    }
    
    public static Vector2d getSFormulaFrom(final Vector2d prev, final Vector2d cur) {
        if (prev.y == cur.y) {
            return null;
        }
        final double a = (cur.x - prev.x) / (cur.y - prev.y);
        final double b = prev.x - a * prev.y;
        return new Vector2d(a, b);
    }
    
    public static Vector2d getTFormulaFrom(final Vector2d prev, final Vector2d cur) {
        if (prev.x == cur.x) {
            return null;
        }
        final double a = (cur.y - prev.y) / (cur.x - prev.x);
        final double b = prev.y - a * prev.x;
        return new Vector2d(a, b);
    }
    
    public static double angle(final Vector2d v) {
        if (v.x == 0.0) {
            return 0.0;
        }
        if (v.y == 0.0) {
            return Double.POSITIVE_INFINITY;
        }
        return Math.abs(v.y) / Math.abs(v.x);
    }
    
    public static double angle(final Vector2d from, final Vector2d to) {
        if (from.x == to.x) {
            return 0.0;
        }
        if (from.y == to.y) {
            return Double.POSITIVE_INFINITY;
        }
        return Math.abs(to.y - from.y) / Math.abs(to.x - from.x);
    }
    
    static {
        V00 = new Vector2d(0.0, 0.0);
        V01 = new Vector2d(0.0, 1.0);
        V10 = new Vector2d(1.0, 0.0);
        V11 = new Vector2d(1.0, 1.0);
        VXX = new Vector2d[] { IntersectionHelper.V00, IntersectionHelper.V01, IntersectionHelper.V11, IntersectionHelper.V10 };
    }
    
    public static class FF
    {
        public Vector2d ft;
        public Vector2d fs;
        
        public void reset() {
            this.ft = null;
            this.fs = null;
        }
    }
}
