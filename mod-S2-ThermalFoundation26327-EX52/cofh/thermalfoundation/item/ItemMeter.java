// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import cofh.core.util.helpers.RecipeHelper;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import java.util.Iterator;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import java.util.Map;
import net.minecraft.client.renderer.ItemMeshDefinition;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.item.Item;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraft.util.ResourceLocation;
import cofh.core.util.StateMapper;
import net.minecraft.util.EnumActionResult;
import net.minecraft.item.EnumRarity;
import cofh.core.util.helpers.ItemHelper;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import javax.annotation.Nullable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.ChatHelper;
import net.minecraft.world.IBlockAccess;
import java.util.List;
import cofh.api.tileentity.ITileInfo;
import cofh.api.block.IBlockInfo;
import cofh.api.block.IConfigGui;
import cofh.core.util.helpers.ServerHelper;
import net.minecraft.util.text.ITextComponent;
import java.util.ArrayList;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

public class ItemMeter extends ItemMulti implements IInitializer
{
    public static ItemStack multimeter;
    
    public ItemMeter() {
        super("thermalfoundation");
        this.func_77655_b("util");
        this.func_77637_a(ThermalFoundation.tabUtils);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    private boolean doMultimeterUseFirst(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        player.func_184609_a(hand);
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        final ArrayList<ITextComponent> info = new ArrayList<ITextComponent>();
        if (ServerHelper.isClientWorld(world)) {
            if (block instanceof IConfigGui || block instanceof IBlockInfo) {
                return true;
            }
            final TileEntity tile = world.func_175625_s(pos);
            return tile instanceof ITileInfo;
        }
        else {
            if (player.func_70093_af() && block instanceof IConfigGui && ((IConfigGui)block).openConfigGui(world, pos, side, player)) {
                return true;
            }
            if (block instanceof IBlockInfo) {
                ((IBlockInfo)block).getBlockInfo((List)info, (IBlockAccess)world, pos, side, player, false);
                ChatHelper.sendIndexedChatMessagesToPlayer(player, (List)info);
                info.clear();
                return true;
            }
            final TileEntity tile = world.func_175625_s(pos);
            if (tile instanceof ITileInfo) {
                ((ITileInfo)tile).getTileInfo((List)info, side, player, false);
                ChatHelper.sendIndexedChatMessagesToPlayer(player, (List)info);
                info.clear();
                return true;
            }
            info.clear();
            return false;
        }
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        switch (Type.values()[ItemHelper.getItemDamage(stack)]) {
            case MULTIMETER: {
                tooltip.add(StringHelper.getInfoText("info.thermalfoundation.util.multimeter.0"));
                tooltip.add(StringHelper.getNoticeText("info.thermalfoundation.util.multimeter.1"));
                break;
            }
        }
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        switch (Type.values()[ItemHelper.getItemDamage(stack)]) {
            case MULTIMETER: {
                return EnumRarity.COMMON;
            }
            default: {
                return EnumRarity.COMMON;
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        return EnumActionResult.FAIL;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        boolean ret = false;
        switch (Type.values()[ItemHelper.getItemDamage(stack)]) {
            case MULTIMETER: {
                ret = this.doMultimeterUseFirst(stack, player, world, pos, side, hitX, hitY, hitZ, hand);
                break;
            }
        }
        return ret ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels() {
        final StateMapper mapper = new StateMapper(this.modName, "util", this.name);
        ModelBakery.registerItemVariants((Item)this, new ResourceLocation[0]);
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)mapper);
        for (final Map.Entry<Integer, ItemMulti.ItemEntry> entry : this.itemMap.entrySet()) {
            ModelLoader.setCustomModelResourceLocation((Item)this, (int)entry.getKey(), new ModelResourceLocation(this.modName + ":util", "type=" + entry.getValue().name));
        }
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("meter"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemMeter.multimeter = this.addItem(Type.MULTIMETER.ordinal(), "multimeter");
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(ItemMeter.multimeter, new Object[] { "C C", "LPL", " G ", 'C', "ingotCopper", 'L', "ingotLead", 'P', ItemMaterial.powerCoilElectrum, 'G', "gearGold" });
        return true;
    }
    
    enum Type
    {
        MULTIMETER, 
        DEBUGGER;
    }
}
