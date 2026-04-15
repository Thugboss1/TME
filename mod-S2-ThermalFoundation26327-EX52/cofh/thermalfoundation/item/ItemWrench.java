// 
// Decompiled by Procyon v0.6.0
// 

package cofh.thermalfoundation.item;

import cofh.core.util.helpers.RecipeHelper;
import cofh.core.render.IModelRegister;
import net.minecraftforge.fml.common.registry.ForgeRegistries;
import net.minecraft.util.math.RayTraceResult;
import javax.annotation.Nonnull;
import net.minecraft.entity.Entity;
import net.minecraft.entity.EntityLivingBase;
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
import net.minecraft.entity.SharedMonsterAttributes;
import com.google.common.collect.HashMultimap;
import cofh.core.util.helpers.ItemHelper;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import cofh.core.util.helpers.BlockHelper;
import cofh.api.block.IDismantleable;
import cofh.core.util.helpers.ServerHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.util.EnumFacing;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import cofh.core.util.helpers.StringHelper;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import javax.annotation.Nullable;
import net.minecraft.world.World;
import cofh.thermalfoundation.ThermalFoundation;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.Optional;
import crazypants.enderio.api.tool.ITool;
import buildcraft.api.tools.IToolWrench;
import cofh.api.item.IToolHammer;
import cofh.core.util.core.IInitializer;
import cofh.core.item.ItemMulti;

@Optional.InterfaceList({ @Optional.Interface(iface = "buildcraft.api.tools.IToolWrench", modid = "buildcraftcore"), @Optional.Interface(iface = "crazypants.enderio.api.tool.ITool", modid = "enderio") })
public class ItemWrench extends ItemMulti implements IInitializer, IToolHammer, IToolWrench, ITool
{
    public static ItemStack wrenchBasic;
    public static ItemStack wrenchHardened;
    public static ItemStack wrenchReinforced;
    public static ItemStack wrenchSignalum;
    public static ItemStack wrenchResonant;
    
    public ItemWrench() {
        super("thermalfoundation");
        this.func_77655_b("util");
        this.func_77637_a(ThermalFoundation.tabUtils);
        this.setHarvestLevel("wrench", 1);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public void func_77624_a(final ItemStack stack, @Nullable final World worldIn, final List<String> tooltip, final ITooltipFlag flagIn) {
        if (StringHelper.displayShiftForDetail && !StringHelper.isShiftKeyDown()) {
            tooltip.add(StringHelper.shiftForDetails());
        }
        if (!StringHelper.isShiftKeyDown()) {
            return;
        }
        tooltip.add(StringHelper.getInfoText("info.thermalfoundation.util.wrench.0"));
        tooltip.add(StringHelper.getFlavorText("info.thermalfoundation.util.wrench.1"));
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final IBlockState state = world.func_180495_p(pos);
        final Block block = state.func_177230_c();
        if (world.func_175623_d(pos)) {
            return EnumActionResult.PASS;
        }
        final PlayerInteractEvent.RightClickBlock event = new PlayerInteractEvent.RightClickBlock(player, hand, pos, side, new Vec3d((double)hitX, (double)hitY, (double)hitZ));
        if (MinecraftForge.EVENT_BUS.post((Event)event) || event.getResult() == Event.Result.DENY || event.getUseBlock() == Event.Result.DENY || event.getUseItem() == Event.Result.DENY) {
            return EnumActionResult.PASS;
        }
        if (ServerHelper.isServerWorld(world) && player.func_70093_af() && block instanceof IDismantleable && ((IDismantleable)block).canDismantle(world, pos, state, player)) {
            ((IDismantleable)block).dismantleBlock(world, pos, state, player, false);
            return EnumActionResult.SUCCESS;
        }
        if (BlockHelper.canRotate(block)) {
            world.func_180501_a(pos, BlockHelper.rotateVanillaBlock(world, state, pos), 3);
            player.func_184609_a(hand);
            return ServerHelper.isServerWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        if (!player.func_70093_af() && block.rotateBlock(world, pos, side)) {
            player.func_184609_a(hand);
            return ServerHelper.isServerWorld(world) ? EnumActionResult.SUCCESS : EnumActionResult.PASS;
        }
        return EnumActionResult.PASS;
    }
    
    public Multimap<String, AttributeModifier> getAttributeModifiers(final EntityEquipmentSlot slot, final ItemStack stack) {
        final int metadata = ItemHelper.getItemDamage(stack);
        final Multimap<String, AttributeModifier> multimap = (Multimap<String, AttributeModifier>)HashMultimap.create();
        if (slot == EntityEquipmentSlot.MAINHAND) {
            multimap.put((Object)SharedMonsterAttributes.field_111264_e.func_111108_a(), (Object)new AttributeModifier(ItemWrench.field_111210_e, "Tool modifier", (metadata > 0) ? 2.0 : 1.0, 0));
        }
        return multimap;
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
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
        return true;
    }
    
    public boolean isUsable(final ItemStack item, final EntityLivingBase user, final Entity entity) {
        return true;
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final BlockPos pos) {
    }
    
    public void toolUsed(final ItemStack item, final EntityLivingBase user, final Entity entity) {
    }
    
    public boolean shouldHideFacades(@Nonnull final ItemStack stack, @Nonnull final EntityPlayer player) {
        return false;
    }
    
    public boolean canUse(@Nonnull final EnumHand stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
        return true;
    }
    
    public void used(@Nonnull final EnumHand stack, @Nonnull final EntityPlayer player, @Nonnull final BlockPos pos) {
    }
    
    public boolean canWrench(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
        return true;
    }
    
    public void wrenchUsed(final EntityPlayer player, final EnumHand hand, final ItemStack wrench, final RayTraceResult rayTrace) {
    }
    
    public boolean preInit() {
        ForgeRegistries.ITEMS.register(this.setRegistryName("wrench"));
        ThermalFoundation.proxy.addIModelRegister((IModelRegister)this);
        ItemWrench.wrenchBasic = this.addItem(0, "wrench0");
        return true;
    }
    
    public boolean initialize() {
        RecipeHelper.addShapedRecipe(ItemWrench.wrenchBasic, new Object[] { "I I", " X ", " I ", 'I', "ingotIron", 'X', "ingotTin" });
        return true;
    }
}
