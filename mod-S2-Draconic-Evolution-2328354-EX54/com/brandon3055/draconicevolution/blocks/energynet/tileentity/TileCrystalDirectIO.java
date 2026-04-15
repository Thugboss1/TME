// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.energynet.tileentity;

import net.minecraft.item.ItemStack;
import net.minecraft.world.World;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.text.TextFormatting;
import java.util.List;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.util.math.BlockPos;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.brandon3055.draconicevolution.client.render.effect.CrystalFXIO;
import com.brandon3055.draconicevolution.client.render.effect.CrystalGLFXBase;
import com.brandon3055.draconicevolution.blocks.energynet.EnergyCrystal;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.block.state.IBlockState;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.brandonscore.lib.EnergyHelper;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedEnum;
import cofh.redstoneflux.api.IEnergyProvider;
import cofh.redstoneflux.api.IEnergyReceiver;

public class TileCrystalDirectIO extends TileCrystalBase implements IEnergyReceiver, IEnergyProvider
{
    public final ManagedEnum<EnumFacing> facing;
    public final ManagedBool outputMode;
    
    public TileCrystalDirectIO() {
        this.facing = (ManagedEnum<EnumFacing>)this.dataManager.register("facing", (IManagedData)new ManagedEnum((Enum)EnumFacing.DOWN)).syncViaTile().saveToTile().finish();
        this.outputMode = (ManagedBool)this.dataManager.register("outputMode", (IManagedData)new ManagedBool(false)).syncViaTile().saveToTile().saveToItem().finish();
    }
    
    @Override
    public void func_73660_a() {
        super.func_73660_a();
        if (this.field_145850_b.field_72995_K) {
            return;
        }
        final TileEntity tile = this.field_145850_b.func_175625_s(this.field_174879_c.func_177972_a((EnumFacing)this.facing.value));
        if (this.outputMode.value && tile != null) {
            this.energyStorage.extractEnergy(EnergyHelper.insertEnergy(tile, this.energyStorage.extractEnergy(this.energyStorage.getMaxExtract(), true), ((EnumFacing)this.facing.value).func_176734_d(), false), false);
        }
    }
    
    public int receiveEnergy(final EnumFacing from, final int maxReceive, final boolean simulate) {
        return (from != null && !this.outputMode.value && from.equals((Object)this.facing.value)) ? this.energyStorage.receiveEnergy(maxReceive, simulate) : 0;
    }
    
    public int extractEnergy(final EnumFacing from, final int maxExtract, final boolean simulate) {
        return (from != null && this.outputMode.value && from.equals((Object)this.facing.value)) ? this.energyStorage.extractEnergy(maxExtract, simulate) : 0;
    }
    
    @Override
    public boolean canConnectEnergy(final EnumFacing from) {
        return from != null && from.equals((Object)this.facing.value);
    }
    
    @Override
    public boolean onBlockActivated(final IBlockState state, final EntityPlayer player, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (player.func_70093_af()) {
            this.outputMode.value = !this.outputMode.value;
            return true;
        }
        return super.onBlockActivated(state, player, hand, side, hitX, hitY, hitZ);
    }
    
    @Override
    public EnergyCrystal.CrystalType getType() {
        return EnergyCrystal.CrystalType.CRYSTAL_IO;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public CrystalGLFXBase createStaticFX() {
        return new CrystalFXIO(this.field_145850_b, this);
    }
    
    public Vec3D getBeamLinkPos(final BlockPos linkTo) {
        return Vec3D.getCenter(this.field_174879_c);
    }
    
    public boolean renderBeamTermination() {
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void addDisplayData(final List<String> displayList) {
        super.addDisplayData(displayList);
        final TextFormatting colour = this.outputMode.value ? TextFormatting.GOLD : TextFormatting.DARK_AQUA;
        displayList.add(I18n.func_135052_a("eNet.de.IOOutput_" + this.outputMode.value + ".info", new Object[] { colour }));
    }
    
    @Override
    public void onTilePlaced(final World world, final BlockPos pos, final EnumFacing placedAgainst, final float hitX, final float hitY, final float hitZ, final EntityPlayer placer, final ItemStack stack) {
        super.onTilePlaced(world, pos, placedAgainst, hitX, hitY, hitZ, placer, stack);
        this.facing.value = (Enum)placedAgainst.func_176734_d();
    }
}
