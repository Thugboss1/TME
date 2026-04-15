// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalexpansion.block.dynamo;

import cofh.core.init.CoreProps;
import net.minecraft.util.EnumFacing;
import cofh.core.util.helpers.AugmentHelper;
import cofh.core.network.PacketBase;
import net.minecraft.nbt.NBTTagCompound;
import cofh.thermalexpansion.gui.container.dynamo.ContainerDynamoEnervation;
import net.minecraft.tileentity.TileEntity;
import cofh.thermalexpansion.gui.client.dynamo.GuiDynamoEnervation;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import cofh.core.render.TextureHelper;
import cofh.thermalfoundation.init.TFFluids;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import cofh.core.util.helpers.ItemHelper;
import cofh.redstoneflux.api.IEnergyContainerItem;
import cofh.core.util.helpers.EnergyHelper;
import cofh.thermalexpansion.util.managers.dynamo.EnervationManager;
import net.minecraft.enchantment.EnchantmentHelper;
import java.util.Arrays;
import net.minecraft.item.ItemStack;
import cofh.thermalexpansion.ThermalExpansion;
import net.minecraftforge.fml.common.registry.GameRegistry;
import java.util.Collection;
import java.util.HashSet;
import cofh.core.util.core.EnergyConfig;

public class TileDynamoEnervation extends TileDynamoBase
{
    protected static final EnergyConfig ENERGY_CONFIG;
    protected static final HashSet<String> VALID_AUGMENTS;
    public static boolean enable;
    public static int basePower;
    protected boolean augmentEnchant;
    
    public static void initialize() {
        TileDynamoEnervation.VALID_AUGMENTS.addAll((Collection<?>)TileDynamoEnervation.VALID_AUGMENTS_BASE);
        TileDynamoEnervation.VALID_AUGMENTS.add("dynamoEnervationEnchant");
        GameRegistry.registerTileEntity((Class)TileDynamoEnervation.class, "thermalexpansion:dynamo_enervation");
        config();
    }
    
    public static void config() {
        final String category = "Dynamo.Enervation";
        TileDynamoEnervation.enable = ThermalExpansion.CONFIG.get(category, "Enable", true);
        final String comment = "Adjust this value to change the Energy generation (in RF/t) for an Enervation Dynamo. This base value will scale with block level and Augments.";
        TileDynamoEnervation.basePower = ThermalExpansion.CONFIG.getConfiguration().getInt("BasePower", category, TileDynamoEnervation.basePower, 10, 1000, comment);
        TileDynamoEnervation.ENERGY_CONFIG.setDefaultParams(TileDynamoEnervation.basePower, TileDynamoEnervation.smallStorage);
    }
    
    public TileDynamoEnervation() {
        Arrays.fill(this.inventory = new ItemStack[1], ItemStack.field_190927_a);
    }
    
    protected String getTileName() {
        return "tile.thermalexpansion.dynamo.enervation.name";
    }
    
    @Override
    protected EnergyConfig getEnergyConfig() {
        return TileDynamoEnervation.ENERGY_CONFIG;
    }
    
    @Override
    protected HashSet<String> getValidAugments() {
        return TileDynamoEnervation.VALID_AUGMENTS;
    }
    
    @Override
    protected boolean canStart() {
        if (this.augmentEnchant) {
            return !EnchantmentHelper.func_82781_a(this.inventory[0]).isEmpty();
        }
        return EnervationManager.getFuelEnergy(this.inventory[0]) > 0;
    }
    
    @Override
    protected void processStart() {
        if (this.augmentEnchant) {
            this.maxFuelRF = EnervationManager.getEnchantEnergy(this.inventory[0]) * this.energyMod / 100;
            this.fuelRF += this.maxFuelRF;
            this.inventory[0] = ItemStack.field_190927_a;
        }
        else if (EnergyHelper.isEnergyContainerItem(this.inventory[0])) {
            final IEnergyContainerItem container = (IEnergyContainerItem)this.inventory[0].func_77973_b();
            this.maxFuelRF = container.extractEnergy(this.inventory[0], container.getEnergyStored(this.inventory[0]), false);
            this.fuelRF += this.maxFuelRF;
        }
        else {
            this.maxFuelRF = EnervationManager.getFuelEnergy(this.inventory[0]) * this.energyMod / 100;
            this.fuelRF += this.maxFuelRF;
            this.inventory[0] = ItemHelper.consumeItem(this.inventory[0]);
        }
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public TextureAtlasSprite getBaseUnderlayTexture() {
        return TextureHelper.getTexture(TFFluids.fluidRedstone.getStill());
    }
    
    public Object getGuiClient(final InventoryPlayer inventory) {
        return new GuiDynamoEnervation(inventory, (TileEntity)this);
    }
    
    public Object getGuiServer(final InventoryPlayer inventory) {
        return new ContainerDynamoEnervation(inventory, (TileEntity)this);
    }
    
    @Override
    public int getScaledDuration(final int scale) {
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, EnervationManager.DEFAULT_ENERGY);
        }
        else if (EnergyHelper.isEnergyContainerItem(this.inventory[0])) {
            return scale;
        }
        return this.fuelRF * scale / this.maxFuelRF;
    }
    
    @Override
    public int getFuelEnergy(final ItemStack stack) {
        return (this.augmentEnchant ? EnervationManager.getEnchantEnergy(stack) : EnervationManager.getFuelEnergy(stack)) * this.energyMod / 100;
    }
    
    @Override
    public void func_145839_a(final NBTTagCompound nbt) {
        super.func_145839_a(nbt);
        this.maxFuelRF = nbt.func_74762_e("FuelMax");
        if (this.maxFuelRF <= 0) {
            this.maxFuelRF = Math.max(this.fuelRF, EnervationManager.DEFAULT_ENERGY);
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
        this.augmentEnchant = false;
    }
    
    @Override
    protected boolean installAugmentToSlot(final int slot) {
        final String id = AugmentHelper.getAugmentIdentifier(this.augments[slot]);
        if (!this.augmentEnchant && "dynamoEnervationEnchant".equals(id)) {
            this.augmentEnchant = true;
            this.hasModeAugment = true;
            this.energyConfig.setDefaultParams(this.energyConfig.maxPower + 4 * this.getBasePower(this.level), TileDynamoEnervation.smallStorage);
            this.energyMod += 25;
            return true;
        }
        return super.installAugmentToSlot(slot);
    }
    
    public boolean func_94041_b(final int slot, final ItemStack stack) {
        return this.augmentEnchant ? (!EnchantmentHelper.func_82781_a(stack).isEmpty()) : (EnervationManager.getFuelEnergy(stack) > 0);
    }
    
    @Override
    public int[] func_180463_a(final EnumFacing side) {
        return (side == null || side.ordinal() != this.facing || this.augmentCoilDuct) ? CoreProps.SINGLE_INVENTORY : CoreProps.EMPTY_INVENTORY;
    }
    
    static {
        ENERGY_CONFIG = new EnergyConfig();
        VALID_AUGMENTS = new HashSet<String>();
        TileDynamoEnervation.enable = true;
        TileDynamoEnervation.basePower = 40;
    }
}
