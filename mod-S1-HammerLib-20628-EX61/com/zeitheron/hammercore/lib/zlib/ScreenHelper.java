// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.hammercore.lib.zlib;

import java.awt.GraphicsEnvironment;
import java.awt.image.BufferedImage;
import java.awt.Robot;
import java.awt.Rectangle;
import java.awt.Point;

public class ScreenHelper
{
    public static final Point screenCenter;
    public static final Rectangle screen;
    public static final Robot robot;
    
    public static void init() {
    }
    
    public static BufferedImage genScreen() {
        final BufferedImage img = ScreenHelper.robot.createScreenCapture(ScreenHelper.screen);
        return img;
    }
    
    static {
        screenCenter = GraphicsEnvironment.getLocalGraphicsEnvironment().getCenterPoint();
        screen = new Rectangle(0, 0, ScreenHelper.screenCenter.x * 2, ScreenHelper.screenCenter.y * 2);
        Robot robo = null;
        try {
            robo = new Robot();
        }
        catch (final Throwable t) {}
        robot = robo;
    }
}
