// 
// Decompiled by Procyon v0.6.0
// 

package com.zuxelus.energycontrol.tileentities;

import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import com.zuxelus.zlib.blocks.FacingBlockActive;
import net.minecraft.world.IBlockAccess;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.network.NetworkManager;
import net.minecraft.network.play.server.SPacketUpdateTileEntity;
import net.minecraft.util.math.BlockPos;
import net.minecraft.tileentity.TileEntity;
import com.zuxelus.energycontrol.EnergyControl;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.ITickable;
import com.zuxelus.zlib.tileentities.TileEntityFacing;

public class TileEntityInfoPanelExtender extends TileEntityFacing implements ITickable, IScreenPart
{
    protected boolean init;
    protected Screen screen;
    private boolean partOfScreen;
    private int coreX;
    private int coreY;
    private int coreZ;
    
    public TileEntityInfoPanelExtender() {
        this.init = false;
        this.screen = null;
        this.partOfScreen = false;
        this.coreX = 0;
        this.coreY = 0;
        this.coreZ = 0;
    }
    
    @Override
    public void setFacing(final int meta) {
        final EnumFacing newFacing = EnumFacing.func_82600_a(meta);
        if (this.facing == newFacing) {
            return;
        }
        this.facing = newFacing;
        if (this.init) {
            EnergyControl.instance.screenManager.unregisterScreenPart(this);
            EnergyControl.instance.screenManager.registerInfoPanelExtender(this);
        }
    }
    
    private void updateScreen() {
        if (this.partOfScreen && this.screen == null) {
            final TileEntity core = this.field_145850_b.func_175625_s(new BlockPos(this.coreX, this.coreY, this.coreZ));
            if (core instanceof TileEntityInfoPanel) {
                this.screen = ((TileEntityInfoPanel)core).getScreen();
                if (this.screen != null) {
                    this.screen.init(true, this.field_145850_b);
                }
            }
        }
        if (this.field_145850_b.field_72995_K && !this.partOfScreen && this.screen != null) {
            this.setScreen(null);
        }
    }
    
    public SPacketUpdateTileEntity func_189518_D_() {
        return new SPacketUpdateTileEntity(this.func_174877_v(), 0, this.func_189517_E_());
    }
    
    public void onDataPacket(final NetworkManager net, final SPacketUpdateTileEntity pkt) {
        this.readProperties(pkt.func_148857_g());
    }
    
    public NBTTagCompound func_189517_E_() {
        NBTTagCompound tag = super.func_189517_E_();
        tag = this.writeProperties(tag);
        return tag;
    }
    
    @Override
    protected void readProperties(final NBTTagCompound tag) {
        super.readProperties(tag);
        if (tag.func_74764_b("partOfScreen")) {
            this.partOfScreen = tag.func_74767_n("partOfScreen");
        }
        if (tag.func_74764_b("coreX")) {
            this.coreX = tag.func_74762_e("coreX");
            this.coreY = tag.func_74762_e("coreY");
            this.coreZ = tag.func_74762_e("coreZ");
        }
        if (this.field_145850_b != null) {
            this.updateScreen();
            if (this.field_145850_b.field_72995_K) {
                this.field_145850_b.func_175664_x(this.field_174879_c);
            }
        }
    }
    
    public void func_145839_a(final NBTTagCompound tag) {
        super.func_145839_a(tag);
        this.readProperties(tag);
    }
    
    @Override
    protected NBTTagCompound writeProperties(NBTTagCompound tag) {
        tag = super.writeProperties(tag);
        tag.func_74757_a("partOfScreen", this.partOfScreen);
        tag.func_74768_a("coreX", this.coreX);
        tag.func_74768_a("coreY", this.coreY);
        tag.func_74768_a("coreZ", this.coreZ);
        return tag;
    }
    
    public NBTTagCompound func_189515_b(final NBTTagCompound tag) {
        return this.writeProperties(super.func_189515_b(tag));
    }
    
    public void func_145843_s() {
        if (!this.field_145850_b.field_72995_K) {
            EnergyControl.instance.screenManager.unregisterScreenPart(this);
        }
        super.func_145843_s();
    }
    
    public void func_73660_a() {
        if (this.init) {
            return;
        }
        if (!this.field_145850_b.field_72995_K && !this.partOfScreen) {
            EnergyControl.instance.screenManager.registerInfoPanelExtender(this);
        }
        this.updateScreen();
        this.init = true;
    }
    
    public void setScreen(final Screen screen) {
        this.screen = screen;
        if (screen != null) {
            this.partOfScreen = true;
            final TileEntityInfoPanel core = screen.getCore((IBlockAccess)this.field_145850_b);
            if (core != null) {
                this.coreX = core.func_174877_v().func_177958_n();
                this.coreY = core.func_174877_v().func_177956_o();
                this.coreZ = core.func_174877_v().func_177952_p();
                final IBlockState stateCore = this.field_145850_b.func_180495_p(core.func_174877_v());
                final IBlockState state = this.field_145850_b.func_180495_p(this.field_174879_c);
                if (state.func_177229_b((IProperty)FacingBlockActive.ACTIVE) != stateCore.func_177229_b((IProperty)FacingBlockActive.ACTIVE)) {
                    this.field_145850_b.func_180501_a(this.field_174879_c, state.func_177231_a((IProperty)FacingBlockActive.ACTIVE), 2);
                }
                return;
            }
        }
        else {
            final IBlockState state2 = this.field_145850_b.func_180495_p(this.field_174879_c);
            if (state2.func_177229_b((IProperty)FacingBlockActive.ACTIVE)) {
                this.field_145850_b.func_180501_a(this.field_174879_c, state2.func_177226_a((IProperty)FacingBlockActive.ACTIVE, (Comparable)false), 2);
            }
        }
        this.partOfScreen = false;
        this.coreX = 0;
        this.coreY = 0;
        this.coreZ = 0;
    }
    
    public Screen getScreen() {
        return this.screen;
    }
    
    public TileEntityInfoPanel getCore() {
        if (this.screen == null) {
            return null;
        }
        return this.screen.getCore((IBlockAccess)this.field_145850_b);
    }
    
    public void updateData() {
    }
    
    public void updateTileEntity() {
        this.notifyBlockUpdate();
    }
    
    public boolean getColored() {
        if (this.screen == null) {
            return false;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        return core != null && core.getColored();
    }
    
    public boolean getPowered() {
        if (this.screen == null) {
            return false;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        return core != null && core.powered;
    }
    
    public int getColorBackground() {
        if (this.screen == null) {
            return 2;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        if (core == null) {
            return 2;
        }
        return core.getColorBackground();
    }
    
    @SideOnly(Side.CLIENT)
    public double func_145833_n() {
        return 65536.0;
    }
    
    public boolean shouldRefresh(final World world, final BlockPos pos, final IBlockState oldState, final IBlockState newSate) {
        return oldState.func_177230_c() != newSate.func_177230_c();
    }
    
    @Override
    public EnumFacing getRotation() {
        if (this.screen == null) {
            return EnumFacing.NORTH;
        }
        final TileEntityInfoPanel core = this.screen.getCore((IBlockAccess)this.field_145850_b);
        if (core == null) {
            return EnumFacing.NORTH;
        }
        return core.getRotation();
    }
    
    @SideOnly(Side.CLIENT)
    public int findTexture() {
        final Screen scr = this.getScreen();
        Label_1263: {
            if (scr != null) {
                final BlockPos pos = this.func_174877_v();
                switch (this.getFacing()) {
                    case UP: {
                        switch (this.getRotation()) {
                            case NORTH: {
                                return this.boolToInt(pos.func_177958_n() == scr.minX) + 2 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 4 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case SOUTH: {
                                return 2 * this.boolToInt(pos.func_177958_n() == scr.minX) + 1 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 4 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 8 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case WEST: {
                                return 8 * this.boolToInt(pos.func_177958_n() == scr.minX) + 4 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 2 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 1 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case EAST: {
                                return 4 * this.boolToInt(pos.func_177958_n() == scr.minX) + 8 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 1 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 2 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            default: {
                                break Label_1263;
                            }
                        }
                        break;
                    }
                    case DOWN: {
                        switch (this.getRotation()) {
                            case NORTH: {
                                return 2 * this.boolToInt(pos.func_177958_n() == scr.minX) + 1 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 4 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case SOUTH: {
                                return this.boolToInt(pos.func_177958_n() == scr.minX) + 2 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 4 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 8 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case WEST: {
                                return 8 * this.boolToInt(pos.func_177958_n() == scr.minX) + 4 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 1 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 2 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            case EAST: {
                                return 4 * this.boolToInt(pos.func_177958_n() == scr.minX) + 8 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 2 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 1 * this.boolToInt(pos.func_177952_p() == scr.maxZ);
                            }
                            default: {
                                break Label_1263;
                            }
                        }
                        break;
                    }
                    case SOUTH: {
                        return 2 * this.boolToInt(pos.func_177958_n() == scr.minX) + 1 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                    case WEST: {
                        return 2 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 1 * this.boolToInt(pos.func_177952_p() == scr.maxZ) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                    case EAST: {
                        return 1 * this.boolToInt(pos.func_177952_p() == scr.minZ) + 2 * this.boolToInt(pos.func_177952_p() == scr.maxZ) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                    case NORTH: {
                        return this.boolToInt(pos.func_177958_n() == scr.minX) + 2 * this.boolToInt(pos.func_177958_n() == scr.maxX) + 8 * this.boolToInt(pos.func_177956_o() == scr.minY) + 4 * this.boolToInt(pos.func_177956_o() == scr.maxY);
                    }
                }
            }
        }
        return 15;
    }
    
    private int boolToInt(final boolean b) {
        return b ? 1 : 0;
    }
}
