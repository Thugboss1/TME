// 
// Decompiled by Procyon v0.6.0
// 

package vazkii.botania.api.subtile;

import net.minecraft.client.gui.ScaledResolution;
import net.minecraft.client.Minecraft;
import vazkii.botania.api.lexicon.LexiconEntry;
import java.util.List;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.ItemStack;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import vazkii.botania.api.BotaniaAPI;
import vazkii.botania.api.internal.VanillaPacketDispatcher;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.world.World;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.util.ResourceLocation;

public class SubTileEntity
{
    public static final ResourceLocation DING_SOUND_EVENT;
    protected TileEntity supertile;
    public int ticksExisted;
    public boolean overgrowth;
    public boolean overgrowthBoost;
    public static final String TAG_TYPE = "type";
    public static final String TAG_TICKS_EXISTED = "ticksExisted";
    
    public SubTileEntity() {
        this.ticksExisted = 0;
        this.overgrowth = false;
        this.overgrowthBoost = false;
    }
    
    public final BlockPos getPos() {
        return this.supertile.func_174877_v();
    }
    
    public final World getWorld() {
        return this.supertile.func_145831_w();
    }
    
    public void setSupertile(final TileEntity tile) {
        this.supertile = tile;
    }
    
    public void onUpdate() {
        ++this.ticksExisted;
    }
    
    public final void writeToPacketNBTInternal(final NBTTagCompound cmp) {
        cmp.func_74768_a("ticksExisted", this.ticksExisted);
        this.writeToPacketNBT(cmp);
    }
    
    public final void readFromPacketNBTInternal(final NBTTagCompound cmp) {
        if (cmp.func_74764_b("ticksExisted")) {
            this.ticksExisted = cmp.func_74762_e("ticksExisted");
        }
        this.readFromPacketNBT(cmp);
    }
    
    public void writeToPacketNBT(final NBTTagCompound cmp) {
    }
    
    public void readFromPacketNBT(final NBTTagCompound cmp) {
    }
    
    public void sync() {
        VanillaPacketDispatcher.dispatchTEToNearbyPlayers(this.supertile);
    }
    
    public String getUnlocalizedName() {
        return BotaniaAPI.getSubTileStringMapping(this.getClass());
    }
    
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation getBlockModel() {
        return BotaniaAPI.internalHandler.getSubTileBlockModelForName(this.getUnlocalizedName());
    }
    
    @SideOnly(Side.CLIENT)
    public ModelResourceLocation getItemModel() {
        return BotaniaAPI.internalHandler.getSubTileItemModelForName(this.getUnlocalizedName());
    }
    
    public boolean onWanded(final EntityPlayer player, final ItemStack wand) {
        return false;
    }
    
    public void onBlockPlacedBy(final World world, final BlockPos pos, final IBlockState state, final EntityLivingBase entity, final ItemStack stack) {
    }
    
    public boolean onBlockActivated(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        return false;
    }
    
    public void onBlockAdded(final World world, final BlockPos pos, final IBlockState state) {
    }
    
    public void onBlockHarvested(final World world, final BlockPos pos, final IBlockState state, final EntityPlayer player) {
    }
    
    public boolean receiveClientEvent(final int id, final int param) {
        return false;
    }
    
    public List<ItemStack> getDrops(final List<ItemStack> list) {
        return list;
    }
    
    public LexiconEntry getEntry() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public BlockPos getBinding() {
        return null;
    }
    
    @SideOnly(Side.CLIENT)
    public RadiusDescriptor getRadius() {
        return null;
    }
    
    public BlockPos toBlockPos() {
        return this.supertile.func_174877_v();
    }
    
    public boolean canSelect(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    public boolean bindTo(final EntityPlayer player, final ItemStack wand, final BlockPos pos, final EnumFacing side) {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void renderHUD(final Minecraft mc, final ScaledResolution res) {
    }
    
    public int getLightValue() {
        return 0;
    }
    
    public int getComparatorInputOverride() {
        return 0;
    }
    
    public int getPowerLevel(final EnumFacing side) {
        return 0;
    }
    
    public boolean isOvergrowthAffected() {
        return true;
    }
    
    public int getSlowdownFactor() {
        if (this.supertile instanceof ISubTileSlowableContainer) {
            final ISubTileSlowableContainer slowable = (ISubTileSlowableContainer)this.supertile;
            return slowable.getSlowdownFactor();
        }
        return 0;
    }
    
    static {
        DING_SOUND_EVENT = new ResourceLocation("botania", "ding");
    }
}
