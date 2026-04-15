// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.device;

import net.minecraft.util.EnumFacing;
import net.minecraft.util.BlockRenderLayer;
import net.minecraftforge.fluids.FluidStack;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraftforge.fml.relauncher.Side;
import cofh.thermalexpansion.ThermalExpansion;
import cofh.core.util.core.SlotConfig;
import cofh.core.util.core.SideConfig;
import cofh.core.block.TileReconfigurable;

public abstract class TileDeviceBase extends TileReconfigurable
{
    public static final SideConfig[] SIDE_CONFIGS;
    public static final SideConfig[] ALT_SIDE_CONFIGS;
    public static final SlotConfig[] SLOT_CONFIGS;
    public static final int[] LIGHT_VALUES;
    protected static boolean enableSecurity;
    public static boolean disableAutoInput;
    public static boolean disableAutoOutput;
    
    public static void config() {
        final String category = "Device";
        String comment = "If TRUE, Devices are securable.";
        TileDeviceBase.enableSecurity = ThermalExpansion.CONFIG.get(category, "Securable", true, comment);
        comment = "If TRUE, most Devices will no longer have Auto-Input functionality. Not recommended, but knock yourself out.";
        TileDeviceBase.disableAutoInput = ThermalExpansion.CONFIG.get(category, "DisableAutoInput", TileDeviceBase.disableAutoInput, comment);
        comment = "If TRUE, most Devices will no longer have Auto-Output functionality. Not recommended, but knock yourself out.";
        TileDeviceBase.disableAutoOutput = ThermalExpansion.CONFIG.get(category, "DisableAutoOutput", TileDeviceBase.disableAutoOutput, comment);
    }
    
    public TileDeviceBase() {
        this.sideConfig = TileDeviceBase.SIDE_CONFIGS[this.getType()];
        this.slotConfig = TileDeviceBase.SLOT_CONFIGS[this.getType()];
        this.setDefaultSides();
        this.hasRedstoneControl = true;
    }
    
    protected Object getMod() {
        return ThermalExpansion.instance;
    }
    
    protected String getModVersion() {
        return "5.5.4";
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.device." + BlockDevice.Type.values()[this.getType()].func_176610_l() + ".name";
    }
    
    public int getLightValue() {
        return this.isActive ? TileDeviceBase.LIGHT_VALUES[this.getType()] : 0;
    }
    
    public boolean isAugmentable() {
        return false;
    }
    
    public boolean enableSecurity() {
        return TileDeviceBase.enableSecurity;
    }
    
    public boolean sendRedstoneUpdates() {
        return true;
    }
    
    public void onRedstoneUpdate() {
        final boolean curActive = this.isActive;
        if (!this.redstoneControlOrDisable()) {
            this.isActive = false;
        }
        this.updateIfChanged(curActive);
    }
    
    public void setDefaultSides() {
        (this.sideCache = this.getDefaultSides())[this.facing] = 0;
    }
    
    protected boolean setLevel(final int level) {
        return false;
    }
    
    protected void setLevelFlags() {
        this.level = 0;
        this.hasRedstoneControl = true;
        if (TileDeviceBase.disableAutoInput) {
            this.hasAutoInput = false;
        }
        if (TileDeviceBase.disableAutoOutput) {
            this.hasAutoOutput = false;
        }
    }
    
    protected void updateIfChanged(final boolean curActive) {
        if (curActive != this.isActive) {
            if (TileDeviceBase.LIGHT_VALUES[this.getType()] != 0) {
                this.updateLighting();
            }
            this.sendTilePacket(Side.CLIENT);
        }
    }
    
    public boolean setFacing(final int side, final boolean alternate) {
        if (side < 2 || side > 5) {
            return false;
        }
        this.facing = (byte)side;
        this.sideCache[this.facing] = 0;
        this.markChunkDirty();
        this.sendTilePacket(Side.CLIENT);
        return true;
    }
    
    public int getNumPasses() {
        return 2;
    }
    
    @SideOnly(Side.CLIENT)
    public TextureAtlasSprite getTexture(final int side, final int pass) {
        if (pass == 0) {
            if (side == 0) {
                return TETextures.DEVICE_BOTTOM;
            }
            if (side == 1) {
                return TETextures.DEVICE_TOP;
            }
            return (side != this.facing) ? TETextures.DEVICE_SIDE : (this.isActive ? TETextures.DEVICE_ACTIVE[this.getType()] : TETextures.DEVICE_FACE[this.getType()]);
        }
        else {
            if (side < 6) {
                return TETextures.CONFIG[this.sideConfig.sideTypes[this.sideCache[side]]];
            }
            return TETextures.DEVICE_SIDE;
        }
    }
    
    public boolean canUpgrade(final ItemStack upgrade) {
        return false;
    }
    
    public boolean installUpgrade(final ItemStack upgrade) {
        return false;
    }
    
    public boolean hasFluidUnderlay() {
        return false;
    }
    
    public FluidStack getRenderFluid() {
        return null;
    }
    
    public int getColorMask(final BlockRenderLayer layer, final EnumFacing side) {
        return -1;
    }
    
    static {
        SIDE_CONFIGS = new SideConfig[BlockDevice.Type.values().length];
        ALT_SIDE_CONFIGS = new SideConfig[BlockDevice.Type.values().length];
        SLOT_CONFIGS = new SlotConfig[BlockDevice.Type.values().length];
        LIGHT_VALUES = new int[BlockDevice.Type.values().length];
        TileDeviceBase.enableSecurity = true;
        TileDeviceBase.disableAutoInput = false;
        TileDeviceBase.disableAutoOutput = false;
    }
}
