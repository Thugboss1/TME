// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import mekanism.common.util.TextComponentGroup;
import javax.annotation.Nullable;
import mekanism.common.util.FieldsAreNonnullByDefault;
import mcp.MethodsReturnNonnullByDefault;
import javax.annotation.ParametersAreNonnullByDefault;
import net.minecraftforge.fml.common.FMLCommonHandler;
import io.netty.buffer.ByteBuf;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.world.IBlockAccess;
import net.minecraft.util.math.RayTraceResult;
import mekanism.common.util.ItemDataUtils;
import java.util.Locale;
import javax.annotation.Nonnull;
import mekanism.common.SideData;
import net.minecraft.tileentity.TileEntity;
import java.util.Arrays;
import net.minecraft.block.Block;
import net.minecraft.inventory.IInventory;
import mekanism.common.tile.prefab.TileEntityContainerBlock;
import mekanism.api.IConfigurable;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ICapabilityProvider;
import mekanism.common.util.CapabilityUtils;
import mekanism.common.capabilities.Capabilities;
import mekanism.common.Mekanism;
import mekanism.common.tile.prefab.TileEntityBasicBlock;
import mekanism.common.util.MekanismUtils;
import mekanism.common.util.SecurityUtils;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import mekanism.common.tile.component.TileComponentConfig;
import mekanism.common.base.ISideConfiguration;
import java.util.Objects;
import mekanism.api.transmitters.TransmissionType;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.common.util.LangUtils;
import mekanism.api.EnumColor;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import cofh.api.item.IToolHammer;
import mekanism.common.base.IItemNetwork;
import buildcraft.api.tools.IToolWrench;
import mekanism.api.IMekWrench;

@Optional.InterfaceList({ @Optional.Interface(iface = "buildcraft.api.tools.IToolWrench", modid = "buildcraftcore"), @Optional.Interface(iface = "cofh.api.item.IToolHammer", modid = "cofhapi") })
public class ItemConfigurator extends ItemEnergized implements IMekWrench, IToolWrench, IItemNetwork, IToolHammer
{
    public final int ENERGY_PER_CONFIGURE = 400;
    public final int ENERGY_PER_ITEM_DUMP = 8;
    
    public ItemConfigurator() {
        super(60000.0);
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        list.add(EnumColor.PINK + LangUtils.localize("gui.state") + ": " + this.getColor(this.getState(itemstack)) + this.getStateDisplay(this.getState(itemstack)));
    }
    
    @Nonnull
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        if (!world.field_72995_K) {
            final Block block = world.func_180495_p(pos).func_177230_c();
            final TileEntity tile = world.func_175625_s(pos);
            if (this.getState(stack).isConfigurating()) {
                final TransmissionType transmissionType = Objects.requireNonNull(this.getState(stack).getTransmission(), "Configurating state requires transmission type");
                if (tile instanceof ISideConfiguration && ((ISideConfiguration)tile).getConfig().supports(transmissionType)) {
                    final ISideConfiguration config = (ISideConfiguration)tile;
                    final SideData initial = config.getConfig().getOutput(transmissionType, side, config.getOrientation());
                    if (initial != TileComponentConfig.EMPTY) {
                        if (!player.func_70093_af()) {
                            player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " " + this.getViewModeText(transmissionType) + ": " + initial.color + initial.localize() + " (" + initial.color.getColoredName() + ")"));
                        }
                        else if (this.getEnergy(stack) >= 400.0) {
                            if (SecurityUtils.canAccess(player, tile)) {
                                this.setEnergy(stack, this.getEnergy(stack) - 400.0);
                                MekanismUtils.incrementOutput(config, transmissionType, MekanismUtils.getBaseOrientation(side, config.getOrientation()));
                                final SideData data = config.getConfig().getOutput(transmissionType, side, config.getOrientation());
                                player.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + EnumColor.GREY + " " + this.getToggleModeText(transmissionType) + ": " + data.color + data.localize() + " (" + data.color.getColoredName() + ")"));
                                if (config instanceof TileEntityBasicBlock) {
                                    Mekanism.packetHandler.sendUpdatePacket((TileEntityBasicBlock)config);
                                }
                            }
                            else {
                                SecurityUtils.displayNoAccess(player);
                            }
                        }
                    }
                    return EnumActionResult.SUCCESS;
                }
                if (CapabilityUtils.hasCapability((ICapabilityProvider)tile, Capabilities.CONFIGURABLE_CAPABILITY, side)) {
                    final IConfigurable config2 = CapabilityUtils.getCapability((ICapabilityProvider)tile, Capabilities.CONFIGURABLE_CAPABILITY, side);
                    if (!SecurityUtils.canAccess(player, tile)) {
                        SecurityUtils.displayNoAccess(player);
                        return EnumActionResult.SUCCESS;
                    }
                    if (player.func_70093_af()) {
                        return config2.onSneakRightClick(player, side);
                    }
                    return config2.onRightClick(player, side);
                }
            }
            else if (this.getState(stack) == ConfiguratorMode.EMPTY) {
                if (tile instanceof TileEntityContainerBlock) {
                    if (SecurityUtils.canAccess(player, tile)) {
                        final IInventory inv = (IInventory)tile;
                        for (int i = 0; i < inv.func_70302_i_(); ++i) {
                            final ItemStack slotStack = inv.func_70301_a(i);
                            if (!slotStack.func_190926_b()) {
                                if (this.getEnergy(stack) < 8.0) {
                                    break;
                                }
                                Block.func_180635_a(world, pos, slotStack.func_77946_l());
                                inv.func_70299_a(i, ItemStack.field_190927_a);
                                this.setEnergy(stack, this.getEnergy(stack) - 8.0);
                            }
                        }
                        return EnumActionResult.SUCCESS;
                    }
                    SecurityUtils.displayNoAccess(player);
                    return EnumActionResult.FAIL;
                }
            }
            else {
                if (this.getState(stack) == ConfiguratorMode.ROTATE) {
                    final EnumFacing[] rotations = block.getValidRotations(world, pos);
                    if (rotations != null && rotations.length > 0) {
                        final List<EnumFacing> l = Arrays.asList(block.getValidRotations(world, pos));
                        if (!player.func_70093_af() && l.contains(side)) {
                            block.rotateBlock(world, pos, side);
                        }
                        else if (player.func_70093_af() && l.contains(side.func_176734_d())) {
                            block.rotateBlock(world, pos, side.func_176734_d());
                        }
                    }
                    return EnumActionResult.SUCCESS;
                }
                if (this.getState(stack) == ConfiguratorMode.WRENCH) {
                    return EnumActionResult.PASS;
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    public String getViewModeText(final TransmissionType type) {
        final String base = LangUtils.localize("tooltip.configurator.viewMode");
        return String.format(base, type.localize().toLowerCase(Locale.ROOT));
    }
    
    public String getToggleModeText(final TransmissionType type) {
        final String base = LangUtils.localize("tooltip.configurator.toggleMode");
        return String.format(base, type.localize());
    }
    
    public String getStateDisplay(final ConfiguratorMode mode) {
        return mode.getName();
    }
    
    public EnumColor getColor(final ConfiguratorMode mode) {
        return mode.getColor();
    }
    
    public void setState(final ItemStack itemstack, final ConfiguratorMode state) {
        ItemDataUtils.setInt(itemstack, "state", state.ordinal());
    }
    
    public ConfiguratorMode getState(final ItemStack itemstack) {
        return ConfiguratorMode.values()[ItemDataUtils.getInt(itemstack, "state")];
    }
    
    @Override
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    @Optional.Method(modid = "buildcraftcore")
    public boolean canWrench(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        return this.canUseWrench(wrench, player, rayTrace.func_178782_a());
    }
    
    @Optional.Method(modid = "buildcraftcore")
    @Override
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
    
    @Override
    public boolean canUseWrench(final ItemStack stack, final EntityPlayer player, final BlockPos pos) {
        return this.getState(stack) == ConfiguratorMode.WRENCH;
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return this.getState(stack) == ConfiguratorMode.WRENCH;
    }
    
    public boolean isUsable(final ItemStack stack, final EntityLivingBase user, final BlockPos pos) {
        return this.getState(stack) == ConfiguratorMode.WRENCH;
    }
    
    public boolean isUsable(final ItemStack stack, final EntityLivingBase user, final Entity entity) {
        return this.getState(stack) == ConfiguratorMode.WRENCH;
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final Entity entity) {
    }
    
    public void handlePacketData(final ItemStack stack, final ByteBuf dataStream) {
        if (FMLCommonHandler.instance().getEffectiveSide().isServer()) {
            final int state = dataStream.readInt();
            this.setState(stack, ConfiguratorMode.values()[state]);
        }
    }
    
    @ParametersAreNonnullByDefault
    @MethodsReturnNonnullByDefault
    @FieldsAreNonnullByDefault
    public enum ConfiguratorMode
    {
        CONFIGURATE_ITEMS("configurate", TransmissionType.ITEM, EnumColor.BRIGHT_GREEN, true), 
        CONFIGURATE_FLUIDS("configurate", TransmissionType.FLUID, EnumColor.BRIGHT_GREEN, true), 
        CONFIGURATE_GASES("configurate", TransmissionType.GAS, EnumColor.BRIGHT_GREEN, true), 
        CONFIGURATE_ENERGY("configurate", TransmissionType.ENERGY, EnumColor.BRIGHT_GREEN, true), 
        CONFIGURATE_HEAT("configurate", TransmissionType.HEAT, EnumColor.BRIGHT_GREEN, true), 
        EMPTY("empty", (TransmissionType)null, EnumColor.DARK_RED, false), 
        ROTATE("rotate", (TransmissionType)null, EnumColor.YELLOW, false), 
        WRENCH("wrench", (TransmissionType)null, EnumColor.PINK, false);
        
        private String name;
        @Nullable
        private final TransmissionType transmissionType;
        private EnumColor color;
        private boolean configurating;
        
        private ConfiguratorMode(final String s, final TransmissionType s1, final EnumColor c, final boolean b) {
            this.name = s;
            this.transmissionType = s1;
            this.color = c;
            this.configurating = b;
        }
        
        public String getName() {
            String name = LangUtils.localize("tooltip.configurator." + this.name);
            if (this.transmissionType != null) {
                name = name + " (" + this.transmissionType.localize() + ")";
            }
            return name;
        }
        
        public ITextComponent getNameComponent() {
            final TextComponentGroup translation = new TextComponentGroup().translation("tooltip.configurator." + this.name);
            if (this.transmissionType != null) {
                translation.string(" (").translation(this.transmissionType.getTranslationKey()).string(")");
            }
            return (ITextComponent)translation;
        }
        
        public EnumColor getColor() {
            return this.color;
        }
        
        public boolean isConfigurating() {
            return this.configurating;
        }
        
        @Nullable
        public TransmissionType getTransmission() {
            switch (this) {
                case CONFIGURATE_ITEMS: {
                    return TransmissionType.ITEM;
                }
                case CONFIGURATE_FLUIDS: {
                    return TransmissionType.FLUID;
                }
                case CONFIGURATE_GASES: {
                    return TransmissionType.GAS;
                }
                case CONFIGURATE_ENERGY: {
                    return TransmissionType.ENERGY;
                }
                case CONFIGURATE_HEAT: {
                    return TransmissionType.HEAT;
                }
                default: {
                    return null;
                }
            }
        }
    }
}
