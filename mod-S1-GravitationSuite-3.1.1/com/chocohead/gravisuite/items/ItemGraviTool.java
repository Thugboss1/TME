// 
// Decompiled by Procyon v0.6.0
// 

package com.chocohead.gravisuite.items;

import java.util.Locale;
import net.minecraft.util.text.TextFormatting;
import ic2.core.item.ElectricItemManager;
import net.minecraft.util.NonNullList;
import net.minecraft.item.EnumRarity;
import com.google.common.collect.HashMultimap;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import ic2.api.item.ElectricItem;
import net.minecraft.block.BlockHorizontal;
import java.util.Iterator;
import net.minecraftforge.common.ForgeHooks;
import net.minecraft.entity.player.EntityPlayerMP;
import ic2.core.util.LogCategory;
import ic2.core.util.ConfigUtil;
import ic2.core.init.MainConfig;
import ic2.api.tile.IWrenchable;
import net.minecraft.tileentity.TileEntity;
import net.minecraft.entity.EntityLivingBase;
import java.util.List;
import ic2.core.item.tool.ItemTreetap;
import ic2.core.ref.BlockName;
import ic2.core.block.TileEntityBarrel;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraft.init.Blocks;
import net.minecraft.world.IBlockAccess;
import ic2.core.util.Util;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.player.UseHoeEvent;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.EnumActionResult;
import com.chocohead.gravisuite.Gravisuite;
import ic2.core.audio.PositionSpec;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import ic2.core.init.Localization;
import ic2.core.util.StackUtil;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.client.renderer.block.model.ModelBakery;
import net.minecraftforge.client.model.ModelLoader;
import net.minecraft.client.renderer.block.model.ModelResourceLocation;
import net.minecraft.item.ItemStack;
import net.minecraft.client.renderer.ItemMeshDefinition;
import ic2.core.ref.ItemName;
import net.minecraft.creativetab.CreativeTabs;
import ic2.core.IC2;
import ic2.core.init.BlocksItems;
import net.minecraft.util.ResourceLocation;
import java.util.Set;
import java.util.Collections;
import net.minecraft.item.Item;
import ic2.core.ref.IItemModelProvider;
import ic2.api.item.IElectricItem;
import net.minecraft.item.ItemTool;

public class ItemGraviTool extends ItemTool implements IElectricItem, IItemModelProvider
{
    protected static final String NAME = "graviTool";
    protected static final double ROTATE;
    protected static final double HOE;
    protected static final double TAP;
    protected static final double SCREW = 500.0;
    
    public ItemGraviTool() {
        super(Item.ToolMaterial.IRON, (Set)Collections.emptySet());
        ((ItemGraviTool)BlocksItems.registerItem((Item)this, new ResourceLocation("gravisuite", "graviTool"))).func_77655_b("graviTool");
        this.func_77656_e(27);
        this.func_77637_a((CreativeTabs)IC2.tabIC2);
        this.field_77864_a = 16.0f;
    }
    
    @SideOnly(Side.CLIENT)
    public void registerModels(final ItemName name) {
        ModelLoader.setCustomMeshDefinition((Item)this, (ItemMeshDefinition)new ItemMeshDefinition() {
            public ModelResourceLocation func_178113_a(final ItemStack stack) {
                GraviToolMode mode;
                if (ItemGraviTool.hasToolMode(stack)) {
                    mode = ItemGraviTool.readToolMode(stack);
                }
                else {
                    mode = GraviToolMode.HOE;
                }
                return mode.model;
            }
        });
        for (final GraviToolMode mode : GraviToolMode.VALUES) {
            ModelBakery.registerItemVariants((Item)this, new ResourceLocation[] { (ResourceLocation)mode.model });
        }
    }
    
    @SideOnly(Side.CLIENT)
    public boolean func_77662_d() {
        return true;
    }
    
    public static boolean hasToolMode(final ItemStack stack) {
        return stack.func_77942_o() && stack.func_77978_p().func_150297_b("toolMode", 3);
    }
    
    public static GraviToolMode readToolMode(final ItemStack stack) {
        return GraviToolMode.getFromID(StackUtil.getOrCreateNbtData(stack).func_74762_e("toolMode"));
    }
    
    public static GraviToolMode readNextToolMode(final ItemStack stack) {
        return GraviToolMode.getFromID(StackUtil.getOrCreateNbtData(stack).func_74762_e("toolMode") + 1);
    }
    
    public static void saveToolMode(final ItemStack stack, final GraviToolMode mode) {
        StackUtil.getOrCreateNbtData(stack).func_74768_a("toolMode", mode.ordinal());
    }
    
    public String func_77658_a() {
        return "gravisuite." + super.func_77658_a().substring(5);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return this.func_77658_a();
    }
    
    public String func_77653_i(final ItemStack stack) {
        if (hasToolMode(stack)) {
            return Localization.translate("gravisuite.graviTool.set", new Object[] { Localization.translate(this.func_77667_c(stack)), Localization.translate(readToolMode(stack).translationName) });
        }
        return Localization.translate(this.func_77667_c(stack));
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        if (IC2.keyboard.isModeSwitchKeyDown(player)) {
            final ItemStack stack = StackUtil.get(player, hand);
            if (world.field_72995_K) {
                IC2.audioManager.playOnce((Object)player, PositionSpec.Hand, "gravisuite:toolChange.ogg", true, IC2.audioManager.getDefaultVolume());
            }
            else {
                final GraviToolMode mode = readNextToolMode(stack);
                saveToolMode(stack, mode);
                Gravisuite.messagePlayer(player, "gravisuite.graviTool.changeTool", mode.colour, mode.translationName);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)super.func_77659_a(world, player, hand);
    }
    
    public EnumActionResult onItemUseFirst(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final float hitX, final float hitY, final float hitZ, final EnumHand hand) {
        final ItemStack stack = StackUtil.get(player, hand);
        switch (readToolMode(stack)) {
            case WRENCH: {
                return this.onWrenchUse(stack, player, world, pos, side) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
            }
            case SCREWDRIVER: {
                return this.onScrewdriverUse(stack, player, world, pos) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
            }
            default: {
                return super.onItemUseFirst(player, world, pos, side, hitX, hitY, hitZ, hand);
            }
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = StackUtil.get(player, hand);
        switch (readToolMode(stack)) {
            case HOE: {
                return this.onHoeUse(stack, player, world, pos, facing) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
            }
            case TREETAP: {
                return this.onTreeTapUse(stack, player, world, pos, facing) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
            }
            default: {
                return super.func_180614_a(player, world, pos, hand, facing, hitX, hitY, hitZ);
            }
        }
    }
    
    protected boolean onHoeUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        if (!player.func_175151_a(pos.func_177972_a(side), side, stack) || !hasNecessaryPower(stack, ItemGraviTool.HOE, player)) {
            return false;
        }
        final UseHoeEvent event = new UseHoeEvent(player, stack, world, pos);
        if (MinecraftForge.EVENT_BUS.post((Event)event)) {
            return false;
        }
        if (event.getResult() == Event.Result.ALLOW) {
            return checkNecessaryPower(stack, ItemGraviTool.HOE, player, true);
        }
        final IBlockState state = Util.getBlockState((IBlockAccess)world, pos);
        final Block block = state.func_177230_c();
        if (side != EnumFacing.DOWN && world.func_175623_d(pos.func_177984_a())) {
            if (block == Blocks.field_150349_c || block == Blocks.field_185774_da) {
                return this.setHoedBlock(stack, player, world, pos, Blocks.field_150458_ak.func_176223_P());
            }
            if (block == Blocks.field_150346_d) {
                switch ((BlockDirt.DirtType)state.func_177229_b((IProperty)BlockDirt.field_176386_a)) {
                    case DIRT: {
                        return this.setHoedBlock(stack, player, world, pos, Blocks.field_150458_ak.func_176223_P());
                    }
                    case COARSE_DIRT: {
                        return this.setHoedBlock(stack, player, world, pos, Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT));
                    }
                }
            }
        }
        return false;
    }
    
    protected boolean setHoedBlock(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final IBlockState state) {
        if (checkNecessaryPower(stack, ItemGraviTool.HOE, player, true)) {
            world.func_184133_a(player, pos, SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
            if (!world.field_72995_K) {
                world.func_180501_a(pos, state, 11);
            }
            return true;
        }
        return false;
    }
    
    protected boolean onTreeTapUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final IBlockState state = Util.getBlockState((IBlockAccess)world, pos);
        final TileEntity te;
        if (side.func_176740_k() == EnumFacing.Axis.Y || !((te = world.func_175625_s(pos)) instanceof TileEntityBarrel)) {
            return state.func_177230_c() == BlockName.rubber_wood.getInstance() && hasNecessaryPower(stack, ItemGraviTool.TAP, player) && ItemTreetap.attemptExtract(player, world, pos, side, state, (List)null) && checkNecessaryPower(stack, ItemGraviTool.TAP, player);
        }
        final TileEntityBarrel barrel = (TileEntityBarrel)te;
        if (barrel.getActive()) {
            return false;
        }
        if (checkNecessaryPower(stack, ItemGraviTool.TAP, player, true)) {
            if (!world.field_72995_K) {
                barrel.setActive(true);
                barrel.onPlaced(stack, (EntityLivingBase)null, side.func_176734_d());
            }
            return true;
        }
        return false;
    }
    
    protected boolean onWrenchUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side) {
        final IBlockState state = Util.getBlockState((IBlockAccess)world, pos);
        final Block block = state.func_177230_c();
        if (block.isAir(state, (IBlockAccess)world, pos)) {
            return false;
        }
        if (block instanceof IWrenchable) {
            final IWrenchable wrenchable = (IWrenchable)block;
            EnumFacing newFacing;
            final EnumFacing current = newFacing = wrenchable.getFacing(world, pos);
            if (IC2.keyboard.isAltKeyDown(player)) {
                final EnumFacing.Axis axis = side.func_176740_k();
                if ((!player.func_70093_af() && side.func_176743_c() == EnumFacing.AxisDirection.POSITIVE) || (player.func_70093_af() && side.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE)) {
                    newFacing = newFacing.func_176732_a(axis);
                }
                else {
                    newFacing = newFacing.func_176732_a(axis).func_176732_a(axis).func_176732_a(axis);
                }
            }
            else if (player.func_70093_af()) {
                newFacing = side.func_176734_d();
            }
            else {
                newFacing = side;
            }
            if (current != newFacing) {
                if (!hasNecessaryPower(stack, ItemGraviTool.ROTATE, player)) {
                    return false;
                }
                if (wrenchable.setFacing(world, pos, newFacing, player)) {
                    return checkNecessaryPower(stack, ItemGraviTool.ROTATE, player);
                }
            }
            if (wrenchable.wrenchCanRemove(world, pos, player)) {
                if (!hasNecessaryPower(stack, ItemGraviTool.ROTATE, player)) {
                    return false;
                }
                if (!world.field_72995_K) {
                    final TileEntity te = world.func_175625_s(pos);
                    if (ConfigUtil.getBool(MainConfig.get(), "protection/wrenchLogging")) {
                        IC2.log.info(LogCategory.PlayerActivity, "Player %s used a wrench to remove the %s (%s) at %s.", new Object[] { player.func_146103_bH().getName() + "/" + player.func_146103_bH().getId(), state, (te != null) ? te.getClass().getSimpleName().replace("TileEntity", "") : "no te", Util.formatPosition((IBlockAccess)world, pos) });
                    }
                    int experience;
                    if (player instanceof EntityPlayerMP) {
                        experience = ForgeHooks.onBlockBreakEvent(world, ((EntityPlayerMP)player).field_71134_c.func_73081_b(), (EntityPlayerMP)player, pos);
                        if (experience < 0) {
                            return false;
                        }
                    }
                    else {
                        experience = 0;
                    }
                    block.func_176208_a(world, pos, state, player);
                    if (!block.removedByPlayer(state, world, pos, player, true)) {
                        return false;
                    }
                    block.func_176206_d(world, pos, state);
                    final List<ItemStack> drops = wrenchable.getWrenchDrops(world, pos, state, te, player, 0);
                    for (final ItemStack drop : drops) {
                        StackUtil.dropAsEntity(world, pos, drop);
                    }
                    if (!player.field_71075_bZ.field_75098_d && experience > 0) {
                        block.func_180637_b(world, pos, experience);
                    }
                }
                return checkNecessaryPower(stack, ItemGraviTool.ROTATE, player);
            }
        }
        return false;
    }
    
    protected boolean onScrewdriverUse(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos) {
        final IBlockState state = Util.getBlockState((IBlockAccess)world, pos);
        final Block block = state.func_177230_c();
        if (!block.isAir(state, (IBlockAccess)world, pos) && block instanceof BlockHorizontal && checkNecessaryPower(stack, 500.0, player)) {
            EnumFacing facing = (EnumFacing)state.func_177229_b((IProperty)BlockHorizontal.field_185512_D);
            if (player.func_70093_af()) {
                facing = facing.func_176735_f();
            }
            else {
                facing = facing.func_176746_e();
            }
            world.func_175656_a(pos, state.func_177226_a((IProperty)BlockHorizontal.field_185512_D, (Comparable)facing));
            return true;
        }
        return false;
    }
    
    public static boolean hasNecessaryPower(final ItemStack stack, final double usage, final EntityPlayer player) {
        ElectricItem.manager.chargeFromArmor(stack, (EntityLivingBase)player);
        return Util.isSimilar(ElectricItem.manager.discharge(stack, usage, Integer.MAX_VALUE, true, false, true), usage);
    }
    
    protected static boolean checkNecessaryPower(final ItemStack stack, final double usage, final EntityPlayer player) {
        return checkNecessaryPower(stack, usage, player, false);
    }
    
    protected static boolean checkNecessaryPower(final ItemStack stack, final double usage, final EntityPlayer player, final boolean supressSound) {
        if (ElectricItem.manager.use(stack, usage, (EntityLivingBase)player)) {
            if (!supressSound && player.field_70170_p.field_72995_K) {
                IC2.audioManager.playOnce((Object)player, PositionSpec.Hand, "gravisuite:wrench.ogg", true, IC2.audioManager.getDefaultVolume());
            }
            return true;
        }
        IC2.platform.messagePlayer(player, Localization.translate("gravisuite.graviTool.noEnergy"), new Object[0]);
        return false;
    }
    
    public boolean func_77644_a(final ItemStack stack, final EntityLivingBase target, final EntityLivingBase attacker) {
        return false;
    }
    
    public boolean func_179218_a(final ItemStack stack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase entityLiving) {
        return true;
    }
    
    public boolean doesSneakBypassUse(final ItemStack stack, final IBlockAccess world, final BlockPos pos, final EntityPlayer player) {
        return true;
    }
    
    public boolean isRepairable() {
        return false;
    }
    
    public int func_77619_b() {
        return 0;
    }
    
    public boolean func_82789_a(final ItemStack toRepair, final ItemStack repair) {
        return false;
    }
    
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot slot) {
        return (Multimap<String, AttributeModifier>)HashMultimap.create();
    }
    
    public EnumRarity func_77613_e(final ItemStack stack) {
        return EnumRarity.UNCOMMON;
    }
    
    public void func_150895_a(final CreativeTabs tab, final NonNullList<ItemStack> items) {
        if (this.func_194125_a(tab)) {
            ElectricItemManager.addChargeVariants((Item)this, (List)items);
        }
    }
    
    public boolean canProvideEnergy(final ItemStack stack) {
        return false;
    }
    
    public double getMaxCharge(final ItemStack stack) {
        return 300000.0;
    }
    
    public int getTier(final ItemStack stack) {
        return 2;
    }
    
    public double getTransferLimit(final ItemStack stack) {
        return 10000.0;
    }
    
    static {
        TAP = (HOE = (ROTATE = 50.0));
    }
    
    public enum GraviToolMode
    {
        HOE(TextFormatting.DARK_GREEN), 
        TREETAP(TextFormatting.GOLD), 
        WRENCH(TextFormatting.AQUA), 
        SCREWDRIVER(TextFormatting.LIGHT_PURPLE);
        
        private final ModelResourceLocation model;
        public final String translationName;
        public final TextFormatting colour;
        private static final GraviToolMode[] VALUES;
        
        private GraviToolMode(final TextFormatting colour) {
            this.model = new ModelResourceLocation("gravisuite:" + "graviTool".toLowerCase(Locale.ENGLISH) + '/' + this.name().toLowerCase(Locale.ENGLISH), (String)null);
            this.translationName = "gravisuite.graviTool." + this.name().toLowerCase(Locale.ENGLISH);
            this.colour = colour;
        }
        
        public static GraviToolMode getFromID(final int ID) {
            return GraviToolMode.VALUES[ID % GraviToolMode.VALUES.length];
        }
        
        static {
            VALUES = values();
        }
    }
}
