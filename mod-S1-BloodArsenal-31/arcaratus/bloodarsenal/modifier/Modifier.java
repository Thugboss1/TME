// 
// Decompiled by Procyon v0.6.0
// 

package arcaratus.bloodarsenal.modifier;

import net.minecraft.nbt.NBTTagCompound;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.block.state.IBlockState;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.Entity;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import java.util.Random;
import net.minecraft.item.EnumAction;

public class Modifier
{
    public static final Modifier EMPTY_MODIFIER;
    public static String tooltipBase;
    private String name;
    private int maxLevel;
    private EnumModifierType type;
    private EnumAction action;
    private boolean hasAltName;
    protected static Random random;
    
    public Modifier(final String name, final int maxLevel, final EnumModifierType type, final EnumAction action) {
        this.hasAltName = false;
        this.name = name;
        this.maxLevel = maxLevel - 1;
        this.type = type;
        this.action = action;
    }
    
    public Modifier(final String name, final int maxLevel, final EnumModifierType type) {
        this(name, maxLevel, type, EnumAction.NONE);
    }
    
    public EnumModifierType getType() {
        return this.type;
    }
    
    public EnumAction getAction() {
        return this.action;
    }
    
    public String getUniqueIdentifier() {
        return "bloodarsenal.modifier." + this.name;
    }
    
    public String getName() {
        return this.name;
    }
    
    public String getUnlocalizedName() {
        return Modifier.tooltipBase + this.name;
    }
    
    public String getAlternateName(final ItemStack itemStack) {
        return "";
    }
    
    public int getMaxLevel() {
        return this.maxLevel;
    }
    
    public void setAltName() {
        this.hasAltName = true;
    }
    
    public boolean hasAltName() {
        return this.hasAltName;
    }
    
    public void onUpdate(final ItemStack itemStack, final World world, final Entity entity, final int itemSlot, final int level) {
    }
    
    public void hitEntity(final ItemStack itemStack, final EntityLivingBase target, final EntityLivingBase attacker, final int level) {
    }
    
    public void onBlockDestroyed(final ItemStack itemStack, final World world, final IBlockState state, final BlockPos pos, final EntityPlayer player, final int level) {
    }
    
    public void onRightClick(final ItemStack itemStack, final World world, final EntityPlayer player, final int level) {
    }
    
    public void onRelease(final ItemStack itemStack, final World world, final EntityPlayer player, final int charge, final int level) {
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final int level) {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public void writeToNBT(final NBTTagCompound tag) {
    }
    
    public void readFromNBT(final NBTTagCompound tag) {
    }
    
    public void writeSpecialNBT(final ItemStack itemStack, final ItemStack extra, final int level) {
    }
    
    public void writeSpecialNBT(final ItemStack itemStack, final int level) {
        this.writeSpecialNBT(itemStack, ItemStack.field_190927_a, level);
    }
    
    public NBTTagCompound getSpecialNBT(final ItemStack itemStack) {
        return null;
    }
    
    public void removeSpecialNBT(final ItemStack itemStack) {
    }
    
    static {
        EMPTY_MODIFIER = new Modifier("", 0, EnumModifierType.HEAD);
        Modifier.tooltipBase = "tooltip.bloodarsenal.modifier.";
        Modifier.random = new Random();
    }
}
