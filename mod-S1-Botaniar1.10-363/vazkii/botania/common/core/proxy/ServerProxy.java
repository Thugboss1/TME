// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.common.core.proxy;

import vazkii.botania.api.boss.IBotaniaBoss;
import vazkii.botania.common.core.helper.Vector3;
import net.minecraftforge.fml.common.FMLCommonHandler;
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

public class ServerProxy implements IProxy
{
    @Override
    public void preInit(final FMLPreInitializationEvent event) {
    }
    
    @Override
    public void init(final FMLInitializationEvent event) {
    }
    
    @Override
    public void postInit(final FMLPostInitializationEvent event) {
    }
    
    @Override
    public void setEntryToOpen(final LexiconEntry entry) {
    }
    
    @Override
    public void setToTutorialIfFirstLaunch() {
    }
    
    @Override
    public void setLexiconStack(final ItemStack stack) {
    }
    
    @Override
    public boolean isTheClientPlayer(final EntityLivingBase entity) {
        return false;
    }
    
    @Override
    public EntityPlayer getClientPlayer() {
        return null;
    }
    
    @Override
    public boolean isClientPlayerWearingMonocle() {
        return false;
    }
    
    @Override
    public String getLastVersion() {
        return "363";
    }
    
    @Override
    public boolean openWikiPage(final World world, final Block block, final RayTraceResult pos) {
        return false;
    }
    
    @Override
    public void setMultiblock(final World world, final int x, final int y, final int z, final double radius, final Block block) {
    }
    
    @Override
    public void removeSextantMultiblock() {
    }
    
    @Override
    public long getWorldElapsedTicks() {
        return FMLCommonHandler.instance().getMinecraftServerInstance().field_71305_c[0].func_82737_E();
    }
    
    @Override
    public void setSparkleFXNoClip(final boolean noclip) {
    }
    
    @Override
    public void setSparkleFXCorrupt(final boolean corrupt) {
    }
    
    @Override
    public void sparkleFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final int m, final boolean fake) {
    }
    
    @Override
    public void setWispFXDistanceLimit(final boolean limit) {
    }
    
    @Override
    public void setWispFXDepthTest(final boolean depth) {
    }
    
    @Override
    public void wispFX(final double x, final double y, final double z, final float r, final float g, final float b, final float size, final float motionx, final float motiony, final float motionz, final float maxAgeMul) {
    }
    
    @Override
    public void lightningFX(final Vector3 vectorStart, final Vector3 vectorEnd, final float ticksPerMeter, final long seed, final int colorOuter, final int colorInner) {
    }
    
    @Override
    public void addBoss(final IBotaniaBoss boss) {
    }
    
    @Override
    public void removeBoss(final IBotaniaBoss boss) {
    }
    
    @Override
    public int getClientRenderDistance() {
        return 0;
    }
    
    @Override
    public Object getEmptyModelBiped() {
        return null;
    }
}
