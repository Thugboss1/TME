// 
// Decompiled by Procyon v0.6.0
// 

package com.zeitheron.thaumicadditions.proxy;

import com.zeitheron.thaumicadditions.tiles.TileSeal;
import net.minecraft.item.ItemStack;
import com.zeitheron.thaumicadditions.TAReconstructed;
import com.zeitheron.thaumicadditions.proxy.fx.FXHandler;
import net.minecraft.util.ResourceLocation;

public class CommonProxy
{
    public static final ResourceLocation TEXTURE_THAUMONOMICON_BG;
    public static final String BUILD = "PUBLIC_BUILD";
    protected FXHandler fx;
    
    public void construct() {
        if ("PUBLIC_BUILD".contains("TRUSTED")) {
            TAReconstructed.LOG.warn("You are running trusted build 22r@bc-270518. We must check that everything is OK before continuing!");
            final String err = SProt.playErr();
            if (err != null) {
                TAReconstructed.LOG.error("Uh oh! Zeitheron detected that you can't play with this test build! Sorry :c");
                throw new RuntimeException(err);
            }
            TAReconstructed.LOG.info("Zeitheron checked everything, you are allowed ;)");
        }
        else if ("PUBLIC_BUILD".contains("DEV")) {
            TAReconstructed.LOG.info("Welcome to Minecraft, developer!");
        }
        else {
            TAReconstructed.LOG.info("You are running general public build 22r@bc-270518. You're fine! ;)");
        }
    }
    
    public void preInit() {
    }
    
    public void init() {
    }
    
    public void postInit() {
    }
    
    protected FXHandler createFX() {
        return new FXHandler();
    }
    
    public FXHandler getFX() {
        if (this.fx == null) {
            this.fx = this.createFX();
        }
        return this.fx;
    }
    
    public int getItemColor(final ItemStack stack, final int layer) {
        return 16777215;
    }
    
    public void viewSeal(final TileSeal tile) {
    }
    
    static {
        TEXTURE_THAUMONOMICON_BG = new ResourceLocation("thaumadditions", "textures/builting/texture_thaumonomicon_bg");
    }
}
