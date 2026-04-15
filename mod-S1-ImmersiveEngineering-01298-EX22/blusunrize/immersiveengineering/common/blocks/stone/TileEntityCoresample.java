// 
// Decompiled by Procyon v0.6.0
// 

package blusunrize.immersiveengineering.common.blocks.stone;

import net.minecraft.world.World;
import java.util.Locale;
import net.minecraftforge.common.DimensionManager;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.block.state.IBlockState;
import javax.annotation.Nullable;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.world.storage.MapData;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import net.minecraft.world.storage.MapDecoration;
import net.minecraft.item.ItemMap;
import blusunrize.immersiveengineering.common.util.ItemNBTHelper;
import net.minecraft.init.Items;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.EnumFacing;
import net.minecraft.item.ItemStack;
import blusunrize.immersiveengineering.common.blocks.IEBlockInterfaces;
import blusunrize.immersiveengineering.common.blocks.TileEntityIEBase;

public class TileEntityCoresample extends TileEntityIEBase implements IEBlockInterfaces.IDirectionalTile, IEBlockInterfaces.ITileDrop, IEBlockInterfaces.IPlayerInteraction, IEBlockInterfaces.IBlockOverlayText
{
    public ItemStack coresample;
    public EnumFacing facing;
    private String[] overlay;
    
    public TileEntityCoresample() {
        this.coresample = ItemStack.field_190927_a;
        this.facing = EnumFacing.NORTH;
        this.overlay = null;
    }
    
    @Override
    public void readCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        this.coresample = new ItemStack(nbt.func_74775_l("coresample"));
        this.facing = EnumFacing.func_82600_a(nbt.func_74762_e("facing"));
    }
    
    @Override
    public void writeCustomNBT(final NBTTagCompound nbt, final boolean descPacket) {
        nbt.func_74782_a("coresample", (NBTBase)this.coresample.func_77955_b(new NBTTagCompound()));
        nbt.func_74768_a("facing", this.facing.ordinal());
    }
    
    @Override
    public EnumFacing getFacing() {
        return this.facing;
    }
    
    @Override
    public void setFacing(final EnumFacing facing) {
        this.facing = facing;
    }
    
    @Override
    public int getFacingLimitation() {
        return 2;
    }
    
    @Override
    public boolean mirrorFacingOnPlacement(final EntityLivingBase placer) {
        return true;
    }
    
    @Override
    public boolean canHammerRotate(final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EntityLivingBase entity) {
        return true;
    }
    
    @Override
    public boolean canRotate(final EnumFacing axis) {
        return true;
    }
    
    @Override
    public boolean interact(final EnumFacing side, final EntityPlayer player, final EnumHand hand, final ItemStack heldItem, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            if (!this.func_145831_w().field_72995_K) {
                final EntityItem entityitem = new EntityItem(this.func_145831_w(), this.func_174877_v().func_177958_n() + 0.5, this.func_174877_v().func_177956_o() + 0.5, this.func_174877_v().func_177952_p() + 0.5, this.getTileDrop(player, this.func_145831_w().func_180495_p(this.func_174877_v())));
                entityitem.func_174869_p();
                this.func_145831_w().func_175698_g(this.func_174877_v());
                this.func_145831_w().func_72838_d((Entity)entityitem);
            }
            return true;
        }
        if (!heldItem.func_190926_b() && heldItem.func_77973_b() == Items.field_151098_aY && ItemNBTHelper.hasKey(this.coresample, "coords")) {
            if (!this.func_145831_w().field_72995_K) {
                final MapData mapData = ((ItemMap)heldItem.func_77973_b()).func_77873_a(heldItem, player.func_130014_f_());
                if (mapData != null) {
                    final int[] coords = ItemNBTHelper.getIntArray(this.coresample, "coords");
                    final String ident = "ie:coresample_" + coords[0] + ";" + coords[1] + ";" + coords[2];
                    final NBTTagCompound mapTagCompound = ItemNBTHelper.getTag(heldItem);
                    final NBTTagList nbttaglist = mapTagCompound.func_150295_c("Decorations", 10);
                    for (int i = 0; i < nbttaglist.func_74745_c(); ++i) {
                        final NBTTagCompound tagCompound = (NBTTagCompound)nbttaglist.func_179238_g(i);
                        if (ident.equalsIgnoreCase(tagCompound.func_74779_i("id"))) {
                            nbttaglist.func_74744_a(i);
                            mapTagCompound.func_74782_a("Decorations", (NBTBase)nbttaglist);
                            mapData.field_76203_h.remove(ident);
                            return true;
                        }
                    }
                    final double sampleX = coords[1] * 16 + 8.5;
                    final double sampleZ = coords[2] * 16 + 8.5;
                    final int mapScale = 1 << mapData.field_76197_d;
                    final float distX = (float)(sampleX - mapData.field_76201_a) / mapScale;
                    final float distZ = (float)(sampleZ - mapData.field_76199_b) / mapScale;
                    if (distX >= -63.0f && distX <= 63.0f && distZ >= -63.0f && distZ <= 63.0f) {
                        final NBTTagCompound tagCompound2 = new NBTTagCompound();
                        tagCompound2.func_74778_a("id", ident);
                        tagCompound2.func_74774_a("type", MapDecoration.Type.TARGET_POINT.func_191163_a());
                        tagCompound2.func_74780_a("x", sampleX);
                        tagCompound2.func_74780_a("z", sampleZ);
                        tagCompound2.func_74780_a("rot", 180.0);
                        nbttaglist.func_74742_a((NBTBase)tagCompound2);
                        mapTagCompound.func_74782_a("Decorations", (NBTBase)nbttaglist);
                    }
                    else {
                        player.func_145747_a((ITextComponent)new TextComponentTranslation("chat.immersiveengineering.info.coresample.mapFail", new Object[0]));
                    }
                }
            }
            return true;
        }
        return false;
    }
    
    @Nullable
    public ITextComponent func_145748_c_() {
        return (ITextComponent)(this.coresample.func_82837_s() ? new TextComponentString(this.coresample.func_82833_r()) : new TextComponentTranslation("item.immersiveengineering.coresample.name", new Object[0]));
    }
    
    @Override
    public ItemStack getTileDrop(final EntityPlayer player, final IBlockState state) {
        return this.coresample;
    }
    
    @Override
    public void readOnPlacement(final EntityLivingBase placer, final ItemStack stack) {
        this.coresample = stack.func_77946_l();
    }
    
    @Override
    public boolean preventInventoryDrop() {
        return true;
    }
    
    @Override
    public String[] getOverlayText(final EntityPlayer player, final RayTraceResult mop, final boolean hammer) {
        if (this.coresample != null && ItemNBTHelper.hasKey(this.coresample, "coords")) {
            if (this.overlay == null) {
                this.overlay = new String[3];
                final int[] coords = ItemNBTHelper.getIntArray(this.coresample, "coords");
                this.overlay[0] = I18n.func_135052_a("chat.immersiveengineering.info.coresample.noMineral", new Object[0]);
                if (ItemNBTHelper.hasKey(this.coresample, "mineral")) {
                    final String mineral = ItemNBTHelper.getString(this.coresample, "mineral");
                    final String unloc = "desc.immersiveengineering.info.mineral." + mineral;
                    final String loc = I18n.func_135052_a(unloc, new Object[0]);
                    this.overlay[0] = TextFormatting.GOLD + I18n.func_135052_a("chat.immersiveengineering.info.coresample.mineral", new Object[] { unloc.equals(loc) ? mineral : loc });
                }
                final World world = (World)DimensionManager.getWorld(coords[0]);
                final String s0 = coords[1] * 16 + ", " + coords[2] * 16;
                final String s2 = coords[1] * 16 + 16 + ", " + (coords[2] * 16 + 16);
                if (world != null && world.field_73011_w != null) {
                    String name = world.field_73011_w.func_186058_p().func_186065_b();
                    if (name.toLowerCase(Locale.ENGLISH).startsWith("the ")) {
                        name = name.substring(4);
                    }
                    this.overlay[1] = name;
                }
                else {
                    this.overlay[1] = "Dimension " + coords[0];
                }
                this.overlay[2] = I18n.func_135052_a("chat.immersiveengineering.info.coresample.pos", new Object[] { s0, s2 });
            }
            return this.overlay;
        }
        return new String[0];
    }
    
    @Override
    public boolean useNixieFont(final EntityPlayer player, final RayTraceResult mop) {
        return false;
    }
}
