// 
// Decompiled by Procyon v0.6.0
// 

package com.creativemd.creativecore.common.utils.math.collision;

import java.util.Arrays;
import javax.vecmath.Tuple2f;
import javax.vecmath.Tuple3f;
import com.creativemd.creativecore.common.utils.math.RotationUtils;
import java.util.ArrayList;
import javax.vecmath.Vector2f;
import java.util.List;
import javax.vecmath.Vector3f;
import net.minecraft.util.EnumFacing;

public class IntersectionHelperAdvanced
{
    public static final int EDGE_Y_0 = 2;
    public static final int EDGE_X_1 = 4;
    public static final int EDGE_Y_1 = 6;
    public static final int EDGE_X_0 = 8;
    public static final int EDGE_EDGE_OFFSET = 2;
    public static final int CORNER_CORNER_OFFSET = 2;
    public static final int CORNER_EDGE_OFFSET = 1;
    public static final int cornerArrayLength = 4;
    public static final int VXX_STEP_SIZE = 2;
    public static final int NONE = 0;
    
    public static List<Vector2f> getIntersectionShape(final float minX, final float minY, final float maxX, final float maxY, final EnumFacing.Axis one, final EnumFacing.Axis two, final Vector3f[] corners) {
        List<Vector2f> result = new ArrayList<Vector2f>(8);
        Vector2f prev = new Vector2f(RotationUtils.get(one, (Tuple3f)corners[corners.length - 1]), RotationUtils.get(two, (Tuple3f)corners[corners.length - 1]));
        Vector2f cur = null;
        int cornerCount = 0;
        int lastIntersectingEdge = 0;
        int firstCornerCount = 0;
        final Ray ray = new Ray();
        for (int ci = 0; ci < corners.length; ++ci) {
            cur = new Vector2f(RotationUtils.get(one, (Tuple3f)corners[ci]), RotationUtils.get(two, (Tuple3f)corners[ci]));
            ray.reset();
            if ((prev.x < minX && cur.x < minX) || (prev.x > maxX && cur.x > maxX) || (prev.y < minY && cur.y < minY) || (prev.y > maxY && cur.y > maxY)) {
                cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, 0, ray, prev, cur);
                if (result.isEmpty()) {
                    firstCornerCount = cornerCount;
                }
                prev = cur;
            }
            else {
                final List<Integer> intersections = new ArrayList<Integer>(2);
                final List<Vector2f> postfix = new ArrayList<Vector2f>(2);
                if (prev.x < minX || prev.x > maxX) {
                    if (prev.y < minY || prev.y > maxY) {
                        float angleCorner = angle(prev, getClosestNormalCorner(minX, minY, maxX, maxY, prev));
                        final float angleCurrent = angle(prev, cur);
                        if (epsilionGreater(angleCorner, angleCurrent)) {
                            if (!epsilionEqualsSmaller(minX, cur.x) || !epsilionEqualsSmaller(cur.x, maxX) || !epsilionEquals(cur.y, (prev.y < minY) ? minY : maxY)) {
                                intersections.add((prev.y < minY) ? 8 : 4);
                            }
                        }
                        else if (epsilionSmaller(angleCorner, angleCurrent)) {
                            if (!epsilionEqualsSmaller(minY, cur.y) || !epsilionEqualsSmaller(cur.y, maxY) || !epsilionEquals(cur.x, (prev.x < minX) ? minX : maxY)) {
                                intersections.add((prev.x < minX) ? 2 : 6);
                            }
                        }
                        else {
                            postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, prev));
                        }
                        if (cur.x < minX || cur.x > maxX || cur.y < minY || cur.y > maxY) {
                            angleCorner = angle(prev, getOpositeClosestNormalCorner(minX, minY, maxX, maxY, prev));
                            if (epsilionGreater(angleCorner, angleCurrent)) {
                                if (!epsilionEqualsSmaller(minY, cur.y) || !epsilionEqualsSmaller(cur.y, maxY) || !epsilionEquals(cur.x, (prev.x < minX) ? maxX : minX)) {
                                    intersections.add((prev.x < minX) ? 6 : 2);
                                }
                            }
                            else if (epsilionSmaller(angleCorner, angleCurrent)) {
                                if (!epsilionEqualsSmaller(minX, cur.x) || !epsilionEqualsSmaller(cur.x, maxX) || !epsilionEquals(cur.y, (prev.y < minY) ? maxY : minY)) {
                                    intersections.add((prev.y < minY) ? 4 : 8);
                                }
                            }
                            else {
                                postfix.add(getOpositeClosestNormalCorner(minX, minY, maxX, maxY, prev));
                            }
                        }
                    }
                    else if ((epsilionEquals(prev.y, minY) && epsilionEquals(cur.y, minY)) || (epsilionEquals(prev.y, maxY) && epsilionEquals(cur.y, maxY))) {
                        if ((!epsilionEqualsSmaller(minX, prev.x) || !epsilionEqualsSmaller(prev.x, maxX) || !epsilionEqualsSmaller(minY, prev.y) || !epsilionEqualsSmaller(prev.y, maxY)) && (prev.x >= minX || !epsilionEquals(cur.x, minX)) && (prev.x <= maxX || !epsilionEquals(cur.x, maxX))) {
                            postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, prev));
                        }
                        if ((!epsilionEqualsSmaller(minX, cur.x) || !epsilionEqualsSmaller(cur.x, maxX) || !epsilionEqualsSmaller(minY, cur.y) || !epsilionEqualsSmaller(cur.y, minY)) && (cur.x >= minX || !epsilionEquals(prev.x, minX)) && (cur.x <= maxX || !epsilionEquals(prev.x, maxX))) {
                            postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                        }
                    }
                    else if ((prev.x < minX && !epsilionEquals(cur.x, minX)) || (prev.x > maxX && !epsilionEquals(cur.x, maxX))) {
                        intersections.add((prev.x < minX) ? 2 : 6);
                        if (cur.x < minX || cur.x > maxX) {
                            if (epsilionEqualsSmaller(minY, cur.y) && epsilionEqualsSmaller(cur.y, maxY) && !epsilionEquals(cur.x, (prev.x < minX) ? maxX : minX)) {
                                intersections.add((cur.x < minX) ? 2 : 6);
                            }
                            else {
                                final float angleCorner = angle(prev, getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                                final float angleCurrent = angle(prev, cur);
                                if (angleCorner > angleCurrent) {
                                    intersections.add((prev.x < minX) ? 6 : 2);
                                }
                                else if (angleCorner < angleCurrent) {
                                    intersections.add((cur.y < minY) ? 8 : 4);
                                }
                                else {
                                    postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                                }
                            }
                        }
                        else if (cur.y < minY || cur.y > maxY) {
                            intersections.add((cur.y < minY) ? 8 : 4);
                        }
                    }
                }
                else if ((epsilionEquals(prev.x, minX) && epsilionEquals(cur.x, minX)) || (epsilionEquals(prev.x, maxX) && epsilionEquals(cur.x, maxX)) || (epsilionEquals(prev.y, minY) && epsilionEquals(cur.y, minY)) || (epsilionEquals(prev.y, maxY) && epsilionEquals(cur.y, maxY))) {
                    if ((prev.x >= minX || !epsilionEquals(cur.x, minX)) && (prev.x <= maxX || !epsilionEquals(cur.x, maxX)) && (prev.y >= minY || !epsilionEquals(cur.y, minY)) && (prev.y <= maxY || !epsilionEquals(cur.y, minY))) {
                        if ((!epsilionEqualsSmaller(minX, prev.x) || !epsilionEqualsSmaller(prev.x, maxX) || !epsilionEqualsSmaller(minY, prev.y) || !epsilionEqualsSmaller(prev.y, maxY)) && (prev.x >= minX || !epsilionEquals(cur.x, minX)) && (prev.x <= maxX || !epsilionEquals(cur.x, maxX)) && (prev.y >= minY || !epsilionEquals(cur.y, minY)) && (prev.y <= maxY || !epsilionEquals(cur.y, maxY))) {
                            postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, prev));
                        }
                        if ((!epsilionEqualsSmaller(minX, cur.x) || !epsilionEqualsSmaller(cur.x, maxX) || !epsilionEqualsSmaller(minY, cur.y) || !epsilionEqualsSmaller(cur.y, maxY)) && (cur.x >= minX || !epsilionEquals(prev.x, minX)) && (cur.x <= maxX || !epsilionEquals(prev.x, maxX)) && (cur.y >= minY || !epsilionEquals(prev.y, minY)) && (cur.y <= maxY || !epsilionEquals(prev.y, maxY))) {
                            postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                        }
                    }
                }
                else if (prev.y < minY || prev.y > maxY) {
                    if ((prev.y >= minY || !epsilionEquals(cur.y, minY)) && (prev.y <= maxY || !epsilionEquals(cur.y, maxY))) {
                        intersections.add((prev.y < maxY) ? 8 : 4);
                        if (cur.x < minX || cur.x > minX) {
                            if (epsilionEqualsSmaller(minY, cur.y) && epsilionEqualsSmaller(cur.y, maxY)) {
                                intersections.add((cur.x < minX) ? 2 : 6);
                            }
                            else {
                                final float angleCorner = angle(prev, getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                                final float angleCurrent = angle(prev, cur);
                                if (angleCorner > angleCurrent) {
                                    intersections.add((cur.x < minX) ? 2 : 6);
                                }
                                else if (angleCorner < angleCurrent) {
                                    intersections.add((prev.y < minY) ? 4 : 8);
                                }
                                else {
                                    postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                                }
                            }
                        }
                        else if (cur.y < minY || cur.y > maxY) {
                            intersections.add((cur.y < minY) ? 8 : 4);
                        }
                    }
                }
                else if ((cur.x >= minX || !epsilionEquals(prev.x, minX)) && (cur.x <= maxX || !epsilionEquals(prev.x, maxX)) && (cur.y >= minY || !epsilionEquals(prev.y, minY)) && (cur.y <= maxY || !epsilionEquals(prev.y, maxY))) {
                    if (cur.x < minX || cur.x > maxX) {
                        if (cur.y < minY || cur.y > maxY) {
                            final float angleCorner = angle(prev, getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                            final float angleCurrent = angle(prev, cur);
                            if (angleCorner > angleCurrent) {
                                intersections.add((cur.x < minX) ? 2 : 6);
                            }
                            else if (angleCorner < angleCurrent) {
                                intersections.add((cur.y < minY) ? 8 : 4);
                            }
                            else {
                                postfix.add(getClosestNormalCorner(minX, minY, maxX, maxY, cur));
                            }
                        }
                        else {
                            intersections.add((cur.x < minX) ? 2 : 6);
                        }
                    }
                    else if (cur.y < minY || cur.y > maxY) {
                        intersections.add((cur.y < minY) ? 8 : 4);
                    }
                }
                for (int i = 0; i < intersections.size(); ++i) {
                    if (!ray.isSet()) {
                        ray.set(prev, cur);
                    }
                    switch (intersections.get(i)) {
                        case 8: {
                            final Vector2f intersection;
                            if ((intersection = ray.intersect(EnumFacing.Axis.Y, minY, minX, maxX)) != null) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, 8, ray, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, 8, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add(intersection);
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                        case 4: {
                            final Vector2f intersection;
                            if ((intersection = ray.intersect(EnumFacing.Axis.Y, maxY, minX, maxX)) != null) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, 4, ray, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, 4, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add(intersection);
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                        case 2: {
                            final Vector2f intersection;
                            if ((intersection = ray.intersect(EnumFacing.Axis.X, minX, minY, maxY)) != null) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, 2, ray, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, 2, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add(intersection);
                                break;
                            }
                            intersections.clear();
                            break;
                        }
                        case 6: {
                            final Vector2f intersection;
                            if ((intersection = ray.intersect(EnumFacing.Axis.X, maxX, minY, maxY)) != null) {
                                if (lastIntersectingEdge != 0) {
                                    cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, 6, ray, prev, cur);
                                    if (cornerCount != 0 && lastIntersectingEdge != 0) {
                                        addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, 6, cornerCount);
                                    }
                                    cornerCount = 0;
                                    lastIntersectingEdge = 0;
                                }
                                result.add(intersection);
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
                            cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, getEdgeFrom(minX, minY, maxX, maxY, result.isEmpty() ? postfix.get(0) : result.get(result.size() - 1)), ray, prev, cur);
                            if (cornerCount != 0) {
                                addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, getEdgeFrom(minX, minY, maxX, maxY, postfix.get(0)), cornerCount);
                            }
                        }
                        cornerCount = 0;
                        lastIntersectingEdge = 0;
                    }
                    for (int i = 0; i < postfix.size(); ++i) {
                        result.add(postfix.get(i));
                    }
                }
                if (epsilionEqualsSmaller(minX, cur.x) && epsilionEqualsSmaller(cur.x, maxX) && epsilionEqualsSmaller(minY, cur.y) && epsilionEqualsSmaller(cur.y, maxY)) {
                    if (lastIntersectingEdge != 0) {
                        if (epsilionEquals(cur.x, minX) || epsilionEquals(cur.x, maxX) || epsilionEquals(cur.y, minY) || epsilionEquals(cur.y, maxY)) {
                            cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, getEdgeFrom(minX, minY, maxX, maxY, cur), ray, prev, cur);
                        }
                        else {
                            cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, getEdgeFrom(minX, minY, maxX, maxY, result.isEmpty() ? cur : result.get(result.size() - 1)), ray, prev, cur);
                        }
                        if (cornerCount != 0 && lastIntersectingEdge != 0) {
                            addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, getEdgeFrom(minX, minY, maxX, maxY, cur), cornerCount);
                        }
                        cornerCount = 0;
                        lastIntersectingEdge = 0;
                    }
                    result.add(new Vector2f(cur));
                }
                else {
                    if (lastIntersectingEdge == 0) {
                        lastIntersectingEdge = getEdgeFrom(minX, minY, maxX, maxY, result.isEmpty() ? prev : result.get(result.size() - 1));
                    }
                    cornerCount += getCornerCount(minX, minY, maxX, maxY, lastIntersectingEdge, 0, ray, prev, cur);
                    if (result.isEmpty()) {
                        firstCornerCount = cornerCount;
                    }
                }
                prev.set((Tuple2f)cur);
            }
        }
        if (firstCornerCount + cornerCount != 0) {
            if (!result.isEmpty()) {
                if (lastIntersectingEdge != 0) {
                    addNormalCorners(minX, minY, maxX, maxY, result, lastIntersectingEdge, getEdgeFrom(minX, minY, maxX, maxY, result.get(0)), firstCornerCount + cornerCount);
                }
            }
            else {
                result = Arrays.asList(new Vector2f(minX, minY), new Vector2f(minX, maxY), new Vector2f(maxX, maxY), new Vector2f(maxX, minY));
            }
        }
        return result;
    }
    
    public static int getCornerCount(final float minX, final float minY, final float maxX, final float maxY, final int lastIntersectingEdge, final int currentIntersectingEdge, final Ray ray, final Vector2f prev, final Vector2f cur) {
        if (prev.x < minX) {
            if (prev.y < minY) {
                if (cur.x > maxX) {
                    if (cur.y > maxY) {
                        if (ray.intersect(EnumFacing.Axis.Y, minY) < minX) {
                            return -4;
                        }
                        return 4;
                    }
                    else {
                        if (cur.y < minY) {
                            return -2;
                        }
                        return -3;
                    }
                }
                else if (epsilionEqualsGreater(cur.x, minX)) {
                    if (cur.y < minY) {
                        return -1;
                    }
                    if (cur.y > maxY) {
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
                    if (epsilionEqualsGreater(cur.y, maxY)) {
                        return 2;
                    }
                    if (cur.y > minY) {
                        return 1;
                    }
                    return 0;
                }
            }
            else if (prev.y > maxY) {
                if (cur.x > maxX) {
                    if (cur.y < minY) {
                        if (ray.intersect(EnumFacing.Axis.Y, minY) < minX) {
                            return -4;
                        }
                        return 4;
                    }
                    else {
                        if (cur.y > maxY) {
                            return 2;
                        }
                        return 3;
                    }
                }
                else if (epsilionEqualsGreater(cur.x, minX)) {
                    if (cur.y < minY) {
                        return -3;
                    }
                    if (cur.y > maxY) {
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
                    if (epsilionEqualsSmaller(cur.y, minY)) {
                        return -2;
                    }
                    if (cur.y < maxY) {
                        return -1;
                    }
                    return 0;
                }
            }
            else if (cur.x > maxX) {
                if (cur.y < minY) {
                    return -3;
                }
                return 3;
            }
            else if (epsilionEqualsGreater(cur.x, minX)) {
                if (cur.y < minY) {
                    return -2;
                }
                if (cur.y > maxY) {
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
                if (cur.y < minY) {
                    return -1;
                }
                if (cur.y > maxY) {
                    return 1;
                }
                return 0;
            }
        }
        else if (prev.x > maxX) {
            if (prev.y < minY) {
                if (cur.x < minX) {
                    if (cur.y > maxY) {
                        if (ray.intersect(EnumFacing.Axis.Y, minY) > maxX) {
                            return -4;
                        }
                        return 4;
                    }
                    else {
                        if (cur.y < minY) {
                            return 2;
                        }
                        return 3;
                    }
                }
                else if (epsilionEqualsSmaller(cur.x, maxX)) {
                    if (cur.y < minY) {
                        return 1;
                    }
                    if (cur.y > maxY) {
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
                    if (cur.y > maxY) {
                        return -2;
                    }
                    if (epsilionEqualsGreater(cur.y, minY)) {
                        return -1;
                    }
                    return 0;
                }
            }
            else if (prev.y > maxY) {
                if (cur.x < minX) {
                    if (cur.y < minY) {
                        if (ray.intersect(EnumFacing.Axis.Y, minY) > maxX) {
                            return -4;
                        }
                        return 4;
                    }
                    else {
                        if (cur.y > maxY) {
                            return -2;
                        }
                        return -3;
                    }
                }
                else if (epsilionEqualsSmaller(cur.x, maxX)) {
                    if (cur.y < minY) {
                        return 3;
                    }
                    if (cur.y > maxY) {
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
                    if (cur.y < minY) {
                        return 2;
                    }
                    if (epsilionEqualsSmaller(cur.y, maxY)) {
                        return 1;
                    }
                    return 0;
                }
            }
            else if (cur.x < minX) {
                if (cur.y < minY) {
                    return 3;
                }
                if (cur.y > maxY) {
                    return -3;
                }
            }
            else if (epsilionEqualsSmaller(cur.x, maxX)) {
                if (cur.y < minY) {
                    return 2;
                }
                if (cur.y > maxY) {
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
                if (cur.y > maxY) {
                    return -1;
                }
                if (cur.y < minY) {
                    return 1;
                }
                return 0;
            }
        }
        else if (prev.y < minY) {
            if (cur.x < minX) {
                if (cur.y < minY) {
                    return 1;
                }
                if (cur.y > maxY) {
                    return 3;
                }
                return 2;
            }
            else if (cur.x > maxX) {
                if (cur.y < minY) {
                    return -1;
                }
                if (cur.y > maxY) {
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
        else if (prev.y > maxY) {
            if (cur.x < minX) {
                if (cur.y < minY) {
                    return -3;
                }
                if (cur.y > maxY) {
                    return -1;
                }
                return -2;
            }
            else if (cur.x > maxX) {
                if (cur.y < minY) {
                    return 3;
                }
                if (cur.y > maxY) {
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
                    if (cur.x < minX) {
                        return 2;
                    }
                    if (epsilionEqualsSmaller(cur.x, maxX)) {
                        return 1;
                    }
                    if (cur.y > maxY) {
                        return -2;
                    }
                    if (epsilionEqualsGreater(cur.y, minY)) {
                        return -1;
                    }
                    return 0;
                }
                case 8: {
                    if (cur.x < minX) {
                        return 1;
                    }
                    if (cur.x > maxX) {
                        return -1;
                    }
                    return 0;
                }
                case 3: {
                    if (cur.x > maxX) {
                        return 2;
                    }
                    if (epsilionEqualsGreater(cur.x, minX)) {
                        return 1;
                    }
                    if (cur.y < minY) {
                        return -2;
                    }
                    if (epsilionEqualsSmaller(cur.y, maxY)) {
                        return -1;
                    }
                    return 0;
                }
                case 4: {
                    if (cur.x < minX) {
                        return -1;
                    }
                    if (cur.x > maxX) {
                        return 1;
                    }
                    return 0;
                }
                case 1: {
                    if (cur.y > maxY) {
                        return 2;
                    }
                    if (epsilionEqualsGreater(cur.y, minY)) {
                        return 1;
                    }
                    if (cur.x > maxX) {
                        return -2;
                    }
                    if (epsilionEqualsGreater(cur.x, minX)) {
                        return -1;
                    }
                    return 0;
                }
                case 2: {
                    if (cur.y < minY) {
                        return -1;
                    }
                    if (cur.y > maxY) {
                        return 1;
                    }
                    return 0;
                }
                case 5: {
                    if (cur.y < minY) {
                        return 2;
                    }
                    if (epsilionEqualsSmaller(cur.y, maxY)) {
                        return 1;
                    }
                    if (cur.x < minX) {
                        return -2;
                    }
                    if (epsilionEqualsSmaller(cur.x, maxX)) {
                        return -1;
                    }
                    return 0;
                }
                case 6: {
                    if (cur.y < minY) {
                        return 1;
                    }
                    if (cur.y > maxY) {
                        return -1;
                    }
                    return 0;
                }
            }
        }
        return 0;
    }
    
    public static Vector2f getCorner(final float minX, final float minY, final float maxX, final float maxY, final int index) {
        switch (index) {
            case 0: {
                return new Vector2f(minX, minY);
            }
            case 1: {
                return new Vector2f(minX, maxY);
            }
            case 2: {
                return new Vector2f(maxX, maxY);
            }
            case 3: {
                return new Vector2f(maxX, minY);
            }
            default: {
                return null;
            }
        }
    }
    
    public static void addNormalCorners(final float minX, final float minY, final float maxX, final float maxY, final List<Vector2f> result, int lastIntersectingEdge, int currentIntersectingEdge, final int cornerCount) {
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
                currentIntersectingEdge += 8;
            }
            for (int i = lastIntersectingEdge; i < currentIntersectingEdge; i += 2) {
                result.add(getCorner(minX, minY, maxX, maxY, (int)(Math.floor(i / 2) % 4.0)));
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
                lastIntersectingEdge += 8;
            }
            int i = lastIntersectingEdge;
            while (true) {
                i -= 2;
                if (i <= currentIntersectingEdge) {
                    break;
                }
                result.add(getCorner(minX, minY, maxX, maxY, (int)(Math.floor(i / 2) % 4.0)));
            }
        }
    }
    
    public static boolean epsilionEquals(float value, final float toCheck) {
        value -= toCheck;
        return value > -1.0E-5f && value < 1.0E-5f;
    }
    
    public static boolean epsilionGreater(final float value, final float toCheck) {
        return value > toCheck && !epsilionEquals(value, toCheck);
    }
    
    public static boolean epsilionSmaller(final float value, final float toCheck) {
        return value < toCheck && !epsilionEquals(value, toCheck);
    }
    
    public static boolean epsilionEqualsGreater(final float value, final float toCheck) {
        return value > toCheck || epsilionEquals(value, toCheck);
    }
    
    public static boolean epsilionEqualsSmaller(final float value, final float toCheck) {
        return value < toCheck || epsilionEquals(value, toCheck);
    }
    
    public static int getEdgeFrom(final float minX, final float minY, final float maxX, final float maxY, final Vector2f vec) {
        if (epsilionEquals(vec.x, minX)) {
            if (epsilionEquals(vec.y, minY)) {
                return 1;
            }
            if (epsilionEquals(vec.y, maxY)) {
                return 3;
            }
            return 2;
        }
        else if (epsilionEquals(vec.x, maxX)) {
            if (epsilionEquals(vec.y, minY)) {
                return 7;
            }
            if (epsilionEquals(vec.y, maxY)) {
                return 5;
            }
            return 6;
        }
        else if (epsilionEquals(vec.y, minY)) {
            if (epsilionEquals(vec.x, minX)) {
                return 9;
            }
            if (epsilionEquals(vec.x, maxX)) {
                return 7;
            }
            return 8;
        }
        else {
            if (!epsilionEquals(vec.y, maxY)) {
                return 0;
            }
            if (epsilionEquals(vec.x, minX)) {
                return 3;
            }
            if (epsilionEquals(vec.x, maxX)) {
                return 5;
            }
            return 4;
        }
    }
    
    public static int getNonantsEdgeFrom(final float minX, final float minY, final float maxX, final float maxY, final Vector2f vec) {
        if (epsilionEqualsSmaller(vec.x, minX)) {
            if (epsilionEqualsSmaller(vec.y, minY)) {
                return 1;
            }
            if (epsilionEqualsGreater(vec.y, maxY)) {
                return 3;
            }
            return 2;
        }
        else if (epsilionEqualsGreater(vec.x, maxX)) {
            if (epsilionEqualsSmaller(vec.y, minY)) {
                return 7;
            }
            if (epsilionEqualsGreater(vec.y, maxY)) {
                return 5;
            }
            return 6;
        }
        else if (epsilionEqualsSmaller(vec.y, minY)) {
            if (epsilionEqualsSmaller(vec.x, minX)) {
                return 9;
            }
            if (epsilionEqualsGreater(vec.x, maxX)) {
                return 7;
            }
            return 8;
        }
        else {
            if (!epsilionEqualsGreater(vec.y, maxY)) {
                return 0;
            }
            if (epsilionEqualsSmaller(vec.x, minX)) {
                return 3;
            }
            if (epsilionEqualsGreater(vec.x, maxX)) {
                return 5;
            }
            return 4;
        }
    }
    
    public static Vector2f getClosestNormalCorner(final float minX, final float minY, final float maxX, final float maxY, final Vector2f vec) {
        if (vec.x < (minX + maxX) / 2.0f) {
            if (vec.y < (minY + maxY) / 2.0f) {
                return new Vector2f(minX, minY);
            }
            return new Vector2f(minX, maxY);
        }
        else {
            if (vec.y < (minY + maxY) / 2.0f) {
                return new Vector2f(maxX, minY);
            }
            return new Vector2f(maxX, maxY);
        }
    }
    
    public static Vector2f getOpositeClosestNormalCorner(final float minX, final float minY, final float maxX, final float maxY, final Vector2f vec) {
        if (vec.x < (minX + maxX) / 2.0f) {
            if (vec.y < (minY + maxY) / 2.0f) {
                return new Vector2f(maxX, maxY);
            }
            return new Vector2f(maxX, minY);
        }
        else {
            if (vec.y < (minY + maxY) / 2.0f) {
                return new Vector2f(minX, maxY);
            }
            return new Vector2f(minX, minY);
        }
    }
    
    public static boolean isBetween(final float min, final float max, final float vec) {
        return epsilionEqualsSmaller(min, vec) && epsilionEqualsSmaller(vec, max);
    }
    
    public static float angle(final Vector2f v) {
        if (v.x == 0.0f) {
            return 0.0f;
        }
        if (v.y == 0.0f) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.abs(v.y) / Math.abs(v.x);
    }
    
    public static float angle(final Vector2f from, final Vector2f to) {
        if (from.x == to.x) {
            return 0.0f;
        }
        if (from.y == to.y) {
            return Float.POSITIVE_INFINITY;
        }
        return Math.abs(to.y - from.y) / Math.abs(to.x - from.x);
    }
    
    private static class Ray
    {
        public Vector2f origin;
        public Vector2f direction;
        private boolean set;
        
        private Ray() {
            this.origin = new Vector2f();
            this.direction = new Vector2f();
            this.set = false;
        }
        
        public void reset() {
            this.set = false;
        }
        
        public boolean isSet() {
            return this.set;
        }
        
        public void set(final Vector2f a, final Vector2f b) {
            this.origin.set((Tuple2f)a);
            this.direction.set((Tuple2f)b);
            this.direction.sub((Tuple2f)a);
            this.direction.normalize();
            this.set = true;
        }
        
        public float intersect(final EnumFacing.Axis axis, final float value) {
            if (axis == EnumFacing.Axis.X) {
                if (this.direction.x == 0.0f) {
                    return Float.NaN;
                }
                return this.origin.y + this.direction.y * (value - this.origin.x) / this.direction.x;
            }
            else {
                if (this.direction.y == 0.0f) {
                    return Float.NaN;
                }
                return this.origin.x + this.direction.x * (value - this.origin.y) / this.direction.y;
            }
        }
        
        public Vector2f intersect(final EnumFacing.Axis axis, final float value, final double min, final double max) {
            if (axis == EnumFacing.Axis.X) {
                if (this.direction.x == 0.0f) {
                    return null;
                }
                final float result = this.origin.y + this.direction.y * (value - this.origin.x) / this.direction.x;
                if (result > min && result < max) {
                    return new Vector2f(value, result);
                }
                return null;
            }
            else {
                if (this.direction.y == 0.0f) {
                    return null;
                }
                final float result = this.origin.x + this.direction.x * (value - this.origin.y) / this.direction.y;
                if (result > min && result < max) {
                    return new Vector2f(result, value);
                }
                return null;
            }
        }
    }
}
