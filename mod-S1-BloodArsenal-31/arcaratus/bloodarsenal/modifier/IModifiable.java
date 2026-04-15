// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import org.apache.commons.lang3.tuple.Pair;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;

public interface IModifiable
{
    Multimap<String, AttributeModifier> getAttributeModifiers();
    
    boolean hasModifier(final String p0);
    
    boolean hasModifier(final Modifier p0);
    
    boolean canApplyModifier(final Modifier p0, final int p1);
    
    boolean markModifierReady(final ItemStack p0, final EntityPlayer p1, final Modifier p2);
    
    boolean applyModifier(final Pair<Modifier, ModifierTracker> p0);
    
    boolean removeModifier(final Modifier p0);
    
    boolean upgradeModifier(final Modifier p0);
    
    void onUpdate(final ItemStack p0, final World p1, final Entity p2, final int p3);
    
    void hitEntity(final ItemStack p0, final EntityLivingBase p1, final EntityLivingBase p2);
    
    void onBlockDestroyed(final ItemStack p0, final World p1, final IBlockState p2, final BlockPos p3, final EntityPlayer p4);
    
    void onRelease(final ItemStack p0, final World p1, final EntityPlayer p2, final int p3);
    
    void onRightClick(final ItemStack p0, final World p1, final EntityPlayer p2);
    
    void readFromNBT(final NBTTagCompound p0);
    
    void writeToNBT(final NBTTagCompound p0, final boolean p1);
    
    void writeDirtyToNBT(final NBTTagCompound p0);
    
    void writeToNBT(final NBTTagCompound p0);
}
