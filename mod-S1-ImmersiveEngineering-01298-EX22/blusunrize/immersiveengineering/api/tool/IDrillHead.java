// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.api.tool;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.util.math.BlockPos;
import com.google.common.collect.ImmutableList;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;

public interface IDrillHead
{
    boolean beforeBlockbreak(final ItemStack p0, final ItemStack p1, final EntityPlayer p2);
    
    void afterBlockbreak(final ItemStack p0, final ItemStack p1, final EntityPlayer p2);
    
    ImmutableList<BlockPos> getExtraBlocksDug(final ItemStack p0, final World p1, final EntityPlayer p2, final RayTraceResult p3);
    
    int getMiningLevel(final ItemStack p0);
    
    float getMiningSpeed(final ItemStack p0);
    
    float getAttackDamage(final ItemStack p0);
    
    int getHeadDamage(final ItemStack p0);
    
    int getMaximumHeadDamage(final ItemStack p0);
    
    void damageHead(final ItemStack p0, final int p1);
    
    @SideOnly(Side.CLIENT)
    TextureAtlasSprite getDrillTexture(final ItemStack p0, final ItemStack p1);
}
