// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.proxy;

import vazkii.botania.api.boss.IBotaniaBoss;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.Block;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.item.ItemStack;
import vazkii.botania.api.lexicon.LexiconEntry;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;

public interface IProxy
{
    void preInit(final FMLPreInitializationEvent p0);
    
    void init(final FMLInitializationEvent p0);
    
    void postInit(final FMLPostInitializationEvent p0);
    
    void setEntryToOpen(final LexiconEntry p0);
    
    void setToTutorialIfFirstLaunch();
    
    void setLexiconStack(final ItemStack p0);
    
    boolean isTheClientPlayer(final EntityLivingBase p0);
    
    EntityPlayer getClientPlayer();
    
    boolean isClientPlayerWearingMonocle();
    
    String getLastVersion();
    
    boolean openWikiPage(final World p0, final Block p1, final RayTraceResult p2);
    
    void setMultiblock(final World p0, final int p1, final int p2, final int p3, final double p4, final Block p5);
    
    void removeSextantMultiblock();
    
    long getWorldElapsedTicks();
    
    void setSparkleFXNoClip(final boolean p0);
    
    void setSparkleFXCorrupt(final boolean p0);
    
    default void sparkleFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final int m) {
        this.sparkleFX(x, y, z, r, g, b, size, m, false);
    }
    
    void sparkleFX(final double p0, final double p1, final double p2, final float p3, final float p4, final float p5, final float p6, final int p7, final boolean p8);
    
    void setWispFXDistanceLimit(final boolean p0);
    
    void setWispFXDepthTest(final boolean p0);
    
    default void wispFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size) {
        this.wispFX(x, y, z, r, g, b, size, 0.0f);
    }
    
    default void wispFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final float gravity) {
        this.wispFX(x, y, z, r, g, b, size, gravity, 1.0f);
    }
    
    default void wispFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final float gravity, final float maxAgeMul) {
        this.wispFX(x, y, z, r, g, b, size, 0.0f, -gravity, 0.0f, maxAgeMul);
    }
    
    default void wispFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final float motionx, final float motiony, final float motionz) {
        this.wispFX(x, y, z, r, g, b, size, motionx, motiony, motionz, 1.0f);
    }
    
    void wispFX(final double p0, final double p1, final double p2, final float p3, final float p4, final float p5, final float p6, final float p7, final float p8, final float p9, final float p10);
    
    default void lightningFX(final Vector3 vectorStart, final Vector3 vectorEnd, final float ticksPerMeter, final int colorOuter, final int colorInner) {
        this.lightningFX(vectorStart, vectorEnd, ticksPerMeter, System.nanoTime(), colorOuter, colorInner);
    }
    
    void lightningFX(final Vector3 p0, final Vector3 p1, final float p2, final long p3, final int p4, final int p5);
    
    void addBoss(final IBotaniaBoss p0);
    
    void removeBoss(final IBotaniaBoss p0);
    
    int getClientRenderDistance();
    
    Object getEmptyModelBiped();
}
