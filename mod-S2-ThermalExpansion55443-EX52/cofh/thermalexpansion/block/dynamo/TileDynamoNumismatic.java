// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import cofh.core.init.CoreProps;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoNumismatic;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoNumismatic;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.thermalexpansion.init.TETextures;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.dynamo.NumismaticManager;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Collection;
import java.util.HashSet;
import cofh.core.util.core.EnergyConfig;

public class TileDynamoNumismatic extends TileDynamoBase
{
    protected static final EnergyConfig ENERGY_CONFIG;
    protected static final HashSet<String> VALID_AUGMENTS;
    public static boolean enable;
    public static int basePower;
    protected boolean augmentGem;
    
    public static void initialize() {
        TileDynamoNumismatic.VALID_AUGMENTS.addAll((Collection<?>)TileDynamoNumismatic.VALID_AUGMENTS_BASE);
        TileDynamoNumismatic.VALID_AUGMENTS.add("dynamoNumismaticGem");
        GameRegistry.registerTileEntity((Class)TileDynamoNumismatic.class, "thermalexpansion:dynamo_numismatic");
        config();
    }
    
    public static void config() {
        final String category = "Dynamo.Numismatic";
        TileDynamoNumismatic.enable = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy generation (in RF/t) for a Numismatic Dynamo. This base value will scale with block level and Augments.";
        TileDynamoNumismatic.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileDynamoNumismatic.basePower, 10, 1000, comment);
        TileDynamoNumismatic.ENERGY_CONFIG.setDefaultParams(TileDynamoNumismatic.basePower, TileDynamoNumismatic.smallStorage);
    }
    
    public TileDynamoNumismatic() {
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.dynamo.numismatic.name";
    }
    
    @Override
    protected EnergyConfig getEnergyConfig() {
        return TileDynamoNumismatic.ENERGY_CONFIG;
    }
    
    @Override
    protected HashSet<String> getValidAugments() {
        return TileDynamoNumismatic.VALID_AUGMENTS;
    }
    
    @Override
    protected boolean canStart() {
        if (this.augmentGem) {
            return NumismaticManager.getGemFuelEnergy(this.inventory[0]) > 0;
        }
        return NumismaticManager.getFuelEnergy(this.inventory[0]) > 0;
    }
    
    @Override
    protected void processStart() {
        if (this.augmentGem) {
            this.maxFuelRF = NumismaticManager.getGemFuelEnergy(this.inventory[0]) * this.energyMod / 100;
        }
        else {
            this.maxFuelRF = NumismaticManager.getFuelEnergy(this.inventory[0]) * this.energyMod / 100;
        }
        this.fuelRF += this.maxFuelRF;
        this.inventory[0] = ItemHelper.consumeItem(this.inventory[0]);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseUnderlayTexture() {
        return TETextures.PORTAL_UNDERLAY;
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiDynamoNumismatic(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerDynamoNumismatic(inventory, (TileEntity)this);
    }
    
    @Override
    public int getScaledDuration(final int scale) {
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, NumismaticManager.DEFAULT_ENERGY);
        }
        return this.fuelRF * scale / this.maxFuelRF;
    }
    
    @Override
    public int getFuelEnergy(final ItemStack stack) {
        return (this.augmentGem ? NumismaticManager.getGemFuelEnergy(stack) : NumismaticManager.getFuelEnergy(stack)) * this.energyMod / 100;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.maxFuelRF = nbt.func_74762_e("FuelMax");
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, NumismaticManager.DEFAULT_ENERGY);
        }
    }
    
    @Override
    public NBTTagCompound func_189515_b(final NBTTagCompound nbt) {
        super.func_189515_b(nbt);
        nbt.func_74768_a("FuelMax", this.maxFuelRF);
        return nbt;
    }
    
    @Override
    public PacketBase getGuiPacket() {
        final PacketBase payload = super.getGuiPacket();
        payload.addInt(this.maxFuelRF);
        return payload;
    }
    
    @Override
    protected void handleGuiPacket(final PacketBase payload) {
        super.handleGuiPacket(payload);
        this.maxFuelRF = payload.getInt();
    }
    
    @Override
    protected void preAugmentInstall() {
        super.preAugmentInstall();
        this.augmentGem = false;
    }
    
    @Override
    protected void postAugmentInstall() {
        super.postAugmentInstall();
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentGem && "dynamoNumismaticGem".equals(id)) {
            this.augmentGem = true;
            this.hasModeAugment = true;
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + 4 * this.getBasePower(this.level), TileDynamoNumismatic.smallStorage);
            this.energyMod += 25;
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.augmentGem ? (NumismaticManager.getGemFuelEnergy(stack) > 0) : (NumismaticManager.getFuelEnergy(stack) > 0);
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return (side == null || side.ordinal() != this.facing || this.augmentCoilDuct) ? CoreProps.SINGLE_INVENTORY : CoreProps.EMPTY_INVENTORY;
    }
    
    static {
        ENERGY_CONFIG = new EnergyConfig();
        VALID_AUGMENTS = new HashSet<String>();
        TileDynamoNumismatic.enable = true;
        TileDynamoNumismatic.basePower = 40;
    }
}
