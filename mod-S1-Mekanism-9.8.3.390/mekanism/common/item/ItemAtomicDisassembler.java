// 
// Decompiled by Procyon v0.6.0
// 

package mekanism.common.item;

import java.util.Arrays;
import java.util.HashMap;
import net.minecraftforge.items.ItemHandlerHelper;
import java.util.HashSet;
import java.util.Map;
import java.util.function.Supplier;
import net.minecraft.entity.SharedMonsterAttributes;
import net.minecraft.entity.ai.attributes.AttributeModifier;
import com.google.common.collect.Multimap;
import net.minecraft.inventory.EntityEquipmentSlot;
import mekanism.common.util.ItemDataUtils;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import net.minecraft.block.properties.IProperty;
import net.minecraft.block.BlockDirt;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.ActionResult;
import net.minecraft.util.EnumHand;
import java.util.Set;
import java.util.Iterator;
import net.minecraft.block.Block;
import net.minecraft.world.IBlockAccess;
import mekanism.api.Coord4D;
import mekanism.common.OreDictCache;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.math.Vec3d;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.math.BlockPos;
import net.minecraft.util.DamageSource;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.EntityLivingBase;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import mekanism.api.EnumColor;
import mekanism.common.util.LangUtils;
import net.minecraft.client.util.ITooltipFlag;
import java.util.List;
import net.minecraft.world.World;
import net.minecraft.init.Blocks;
import net.minecraft.item.ItemStack;
import javax.annotation.Nonnull;
import net.minecraft.block.state.IBlockState;
import mekanism.common.config.MekanismConfig;

public class ItemAtomicDisassembler extends ItemEnergized
{
    public ItemAtomicDisassembler() {
        super(MekanismConfig.current().general.disassemblerBatteryCapacity.val());
    }
    
    public boolean canHarvestBlock(@Nonnull final IBlockState state, final ItemStack stack) {
        return state.func_177230_c() != Blocks.field_150357_h;
    }
    
    @SideOnly(Side.CLIENT)
    @Override
    public void func_77624_a(final ItemStack itemstack, final World world, final List<String> list, final ITooltipFlag flag) {
        super.func_77624_a(itemstack, world, list, flag);
        final Mode mode = this.getMode(itemstack);
        list.add(LangUtils.localize("tooltip.mode") + ": " + EnumColor.INDIGO + mode.getModeName());
        list.add(LangUtils.localize("tooltip.efficiency") + ": " + EnumColor.INDIGO + mode.getEfficiency());
    }
    
    public boolean func_77644_a(final ItemStack itemstack, final EntityLivingBase target, final EntityLivingBase attacker) {
        final double energy = this.getEnergy(itemstack);
        final int energyCost = MekanismConfig.current().general.disassemblerEnergyUsageWeapon.val();
        final int minDamage = MekanismConfig.current().general.disassemblerDamageMin.val();
        final int damageDifference = MekanismConfig.current().general.disassemblerDamageMax.val() - minDamage;
        double percent = 1.0;
        if (energy < energyCost && energyCost != 0) {
            percent = energy / energyCost;
        }
        final float damage = (float)(minDamage + damageDifference * percent);
        if (attacker instanceof EntityPlayer) {
            target.func_70097_a(DamageSource.func_76365_a((EntityPlayer)attacker), damage);
        }
        else {
            target.func_70097_a(DamageSource.func_76358_a(attacker), damage);
        }
        if (energy > 0.0) {
            this.setEnergy(itemstack, energy - energyCost);
        }
        return false;
    }
    
    public float func_150893_a(final ItemStack itemstack, final IBlockState state) {
        return (this.getEnergy(itemstack) != 0.0) ? ((float)this.getMode(itemstack).getEfficiency()) : 1.0f;
    }
    
    public boolean func_179218_a(final ItemStack itemstack, final World world, final IBlockState state, final BlockPos pos, final EntityLivingBase entityliving) {
        this.setEnergy(itemstack, this.getEnergy(itemstack) - this.getDestroyEnergy(itemstack, state.func_185887_b(world, pos)));
        return true;
    }
    
    private RayTraceResult doRayTrace(final IBlockState state, final BlockPos pos, final EntityPlayer player) {
        final Vec3d positionEyes = player.func_174824_e(1.0f);
        final Vec3d playerLook = player.func_70676_i(1.0f);
        final double blockReachDistance = player.func_110140_aT().func_111151_a(EntityPlayer.REACH_DISTANCE).func_111126_e();
        final Vec3d maxReach = positionEyes.func_72441_c(playerLook.field_72450_a * blockReachDistance, playerLook.field_72448_b * blockReachDistance, playerLook.field_72449_c * blockReachDistance);
        final RayTraceResult res = state.func_185910_a(player.field_70170_p, pos, playerLook, maxReach);
        return (res != null) ? res : new RayTraceResult(RayTraceResult.Type.MISS, Vec3d.field_186680_a, EnumFacing.UP, pos);
    }
    
    public boolean onBlockStartBreak(final ItemStack itemstack, final BlockPos pos, final EntityPlayer player) {
        super.onBlockStartBreak(itemstack, pos, player);
        if (!player.field_70170_p.field_72995_K && !player.field_71075_bZ.field_75098_d) {
            final Mode mode = this.getMode(itemstack);
            final boolean extended = mode == Mode.EXTENDED_VEIN;
            if (extended || mode == Mode.VEIN) {
                final IBlockState state = player.field_70170_p.func_180495_p(pos);
                Block block = state.func_177230_c();
                if (block == Blocks.field_150439_ay) {
                    block = Blocks.field_150450_ax;
                }
                final RayTraceResult raytrace = this.doRayTrace(state, pos, player);
                final ItemStack stack = block.getPickBlock(state, raytrace, player.field_70170_p, pos, player);
                final List<String> names = OreDictCache.getOreDictName(stack);
                boolean isOre = false;
                for (final String s : names) {
                    if (s.startsWith("ore") || s.equals("logWood")) {
                        isOre = true;
                        break;
                    }
                }
                if (isOre || extended) {
                    final Coord4D orig = new Coord4D(pos, player.field_70170_p);
                    final Set<Coord4D> found = new Finder(player, stack, orig, raytrace, extended ? MekanismConfig.current().general.disassemblerMiningRange.val() : -1).calc();
                    for (final Coord4D coord : found) {
                        if (coord.equals(orig)) {
                            continue;
                        }
                        final int destroyEnergy = this.getDestroyEnergy(itemstack, coord.getBlockState((IBlockAccess)player.field_70170_p).func_185887_b(player.field_70170_p, coord.getPos()));
                        if (this.getEnergy(itemstack) < destroyEnergy) {
                            continue;
                        }
                        final Block block2 = coord.getBlock((IBlockAccess)player.field_70170_p);
                        block2.func_176208_a(player.field_70170_p, coord.getPos(), state, player);
                        player.field_70170_p.func_175718_b(2001, coord.getPos(), Block.func_176210_f(state));
                        player.field_70170_p.func_175698_g(coord.getPos());
                        block2.func_180663_b(player.field_70170_p, coord.getPos(), state);
                        block2.func_176226_b(player.field_70170_p, coord.getPos(), state, 0);
                        this.setEnergy(itemstack, this.getEnergy(itemstack) - destroyEnergy);
                    }
                }
            }
        }
        return false;
    }
    
    public boolean func_77662_d() {
        return true;
    }
    
    @Nonnull
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer entityplayer, @Nonnull final EnumHand hand) {
        final ItemStack itemstack = entityplayer.func_184586_b(hand);
        if (entityplayer.func_70093_af()) {
            if (!world.field_72995_K) {
                this.toggleMode(itemstack);
                final Mode mode = this.getMode(itemstack);
                entityplayer.func_145747_a((ITextComponent)new TextComponentString(EnumColor.DARK_BLUE + "[Mekanism]" + " " + EnumColor.GREY + LangUtils.localize("tooltip.modeToggle") + " " + EnumColor.INDIGO + mode.getModeName() + EnumColor.AQUA + " (" + mode.getEfficiency() + ")"));
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)itemstack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)itemstack);
    }
    
    @Nonnull
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing side, final float hitX, final float hitY, final float hitZ) {
        if (!player.func_70093_af()) {
            final ItemStack stack = player.func_184586_b(hand);
            final int diameter = this.getMode(stack).getDiameter();
            if (diameter > 0) {
                final Block block = world.func_180495_p(pos).func_177230_c();
                if (block == Blocks.field_150346_d || block == Blocks.field_185774_da) {
                    return this.useItemAs(player, world, pos, side, stack, diameter, this::useHoe);
                }
                if (block == Blocks.field_150349_c) {
                    return this.useItemAs(player, world, pos, side, stack, diameter, this::useShovel);
                }
            }
        }
        return EnumActionResult.PASS;
    }
    
    private EnumActionResult useItemAs(final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing side, final ItemStack stack, final int diameter, final ItemUseConsumer consumer) {
        final double energy = this.getEnergy(stack);
        final int hoeUsage = MekanismConfig.current().general.disassemblerEnergyUsageHoe.val();
        if (energy < hoeUsage || consumer.use(stack, player, world, pos, side) == EnumActionResult.FAIL) {
            return EnumActionResult.FAIL;
        }
        double energyUsed = hoeUsage;
        for (int radius = (diameter - 1) / 2, x = -radius; x <= radius; ++x) {
            for (int z = -radius; z <= radius && energyUsed + hoeUsage <= energy; ++z) {
                if ((x != 0 || z != 0) && consumer.use(stack, player, world, pos.func_177982_a(x, 0, z), side) == EnumActionResult.SUCCESS) {
                    energyUsed += hoeUsage;
                }
            }
        }
        this.setEnergy(stack, energy - energyUsed);
        return EnumActionResult.SUCCESS;
    }
    
    private EnumActionResult useHoe(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing facing) {
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, stack)) {
            return EnumActionResult.FAIL;
        }
        final int hook = ForgeEventFactory.onHoeUse(stack, player, world, pos);
        if (hook != 0) {
            return (hook > 0) ? EnumActionResult.SUCCESS : EnumActionResult.FAIL;
        }
        if (facing != EnumFacing.DOWN && world.func_175623_d(pos.func_177984_a())) {
            final IBlockState state = world.func_180495_p(pos);
            final Block block = state.func_177230_c();
            IBlockState newState = null;
            if (block == Blocks.field_150349_c || block == Blocks.field_185774_da) {
                newState = Blocks.field_150458_ak.func_176223_P();
            }
            else if (block == Blocks.field_150346_d) {
                final BlockDirt.DirtType type = (BlockDirt.DirtType)state.func_177229_b((IProperty)BlockDirt.field_176386_a);
                if (type == BlockDirt.DirtType.DIRT) {
                    newState = Blocks.field_150458_ak.func_176223_P();
                }
                else if (type == BlockDirt.DirtType.COARSE_DIRT) {
                    newState = Blocks.field_150346_d.func_176223_P().func_177226_a((IProperty)BlockDirt.field_176386_a, (Comparable)BlockDirt.DirtType.DIRT);
                }
            }
            if (newState != null) {
                this.setBlock(stack, player, world, pos, newState);
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    private EnumActionResult useShovel(final ItemStack stack, final EntityPlayer player, final World world, final BlockPos pos, final EnumFacing facing) {
        if (!player.func_175151_a(pos.func_177972_a(facing), facing, stack)) {
            return EnumActionResult.FAIL;
        }
        if (facing != EnumFacing.DOWN && world.func_175623_d(pos.func_177984_a())) {
            final Block block = world.func_180495_p(pos).func_177230_c();
            if (block == Blocks.field_150349_c) {
                this.setBlock(stack, player, world, pos, Blocks.field_185774_da.func_176223_P());
                return EnumActionResult.SUCCESS;
            }
        }
        return EnumActionResult.PASS;
    }
    
    private void setBlock(final ItemStack stack, final EntityPlayer player, final World worldIn, final BlockPos pos, final IBlockState state) {
        worldIn.func_184133_a(player, pos, SoundEvents.field_187693_cj, SoundCategory.BLOCKS, 1.0f, 1.0f);
        if (!worldIn.field_72995_K) {
            worldIn.func_180501_a(pos, state, 11);
            stack.func_77972_a(1, (EntityLivingBase)player);
        }
    }
    
    private int getDestroyEnergy(final ItemStack itemStack, final float hardness) {
        final int destroyEnergy = MekanismConfig.current().general.disassemblerEnergyUsage.val() * this.getMode(itemStack).getEfficiency();
        return (hardness == 0.0f) ? (destroyEnergy / 2) : destroyEnergy;
    }
    
    public Mode getMode(final ItemStack itemStack) {
        return Mode.getFromInt(ItemDataUtils.getInt(itemStack, "mode"));
    }
    
    public void toggleMode(final ItemStack itemStack) {
        ItemDataUtils.setInt(itemStack, "mode", Mode.getNextEnabledAsInt(this.getMode(itemStack)));
    }
    
    @Override
    public boolean canSend(final ItemStack itemStack) {
        return false;
    }
    
    @Nonnull
    @Deprecated
    public Multimap<String, AttributeModifier> func_111205_h(final EntityEquipmentSlot equipmentSlot) {
        final Multimap<String, AttributeModifier> multiMap = (Multimap<String, AttributeModifier>)super.func_111205_h(equipmentSlot);
        if (equipmentSlot == EntityEquipmentSlot.MAINHAND) {
            multiMap.put((Object)SharedMonsterAttributes.field_188790_f.func_111108_a(), (Object)new AttributeModifier(ItemAtomicDisassembler.field_185050_h, "Weapon modifier", -2.4000000953674316, 0));
        }
        return multiMap;
    }
    
    public enum Mode
    {
        NORMAL("normal", 20, 3, () -> true), 
        SLOW("slow", 8, 1, () -> MekanismConfig.current().general.disassemblerSlowMode.val()), 
        FAST("fast", 128, 5, () -> MekanismConfig.current().general.disassemblerFastMode.val()), 
        VEIN("vein", 20, 3, () -> MekanismConfig.current().general.disassemblerVeinMining.val()), 
        EXTENDED_VEIN("extended_vein", 20, 3, () -> MekanismConfig.current().general.disassemblerExtendedMining.val()), 
        OFF("off", 0, 0, () -> true);
        
        private final Supplier<Boolean> checkEnabled;
        private final String mode;
        private final int efficiency;
        private final int diameter;
        
        private Mode(final String mode, final int efficiency, final int diameter, final Supplier<Boolean> checkEnabled) {
            this.mode = mode;
            this.efficiency = efficiency;
            this.diameter = diameter;
            this.checkEnabled = checkEnabled;
        }
        
        public static Mode getFromInt(final int ordinal) {
            final Mode[] values = values();
            final Mode mode = values[ordinal % values.length];
            return mode.isEnabled() ? mode : Mode.NORMAL;
        }
        
        public static int getNextEnabledAsInt(final Mode mode) {
            Mode next;
            for (next = mode.getNext(); !next.isEnabled(); next = next.getNext()) {}
            return next.ordinal();
        }
        
        private Mode getNext() {
            final Mode[] values = values();
            return values[(this.ordinal() + 1) % values.length];
        }
        
        public String getModeName() {
            return LangUtils.localize("mekanism.tooltip.disassembler." + this.mode);
        }
        
        public int getEfficiency() {
            return this.efficiency;
        }
        
        public int getDiameter() {
            return this.diameter;
        }
        
        public boolean isEnabled() {
            return this.checkEnabled.get();
        }
    }
    
    public static class Finder
    {
        public static Map<Block, List<Block>> ignoreBlocks;
        private final EntityPlayer player;
        public final World world;
        public final ItemStack stack;
        public final Coord4D location;
        public final Set<Coord4D> found;
        private final RayTraceResult rayTraceResult;
        private final Block startBlock;
        private final boolean isWood;
        private final int maxRange;
        private final int maxCount;
        
        public Finder(final EntityPlayer p, final ItemStack s, final Coord4D loc, final RayTraceResult traceResult, final int range) {
            this.found = new HashSet<Coord4D>();
            this.player = p;
            this.world = p.field_70170_p;
            this.stack = s;
            this.location = loc;
            this.startBlock = loc.getBlock((IBlockAccess)this.world);
            this.rayTraceResult = traceResult;
            this.isWood = OreDictCache.getOreDictName(this.stack).contains("logWood");
            this.maxRange = range;
            this.maxCount = MekanismConfig.current().general.disassemblerMiningCount.val() - 1;
        }
        
        public void loop(final Coord4D pointer) {
            if (this.found.contains(pointer) || this.found.size() > this.maxCount) {
                return;
            }
            this.found.add(pointer);
            for (final EnumFacing side : EnumFacing.field_82609_l) {
                final Coord4D coord = pointer.offset(side);
                if (this.maxRange <= 0 || this.location.distanceTo(coord) <= this.maxRange) {
                    if (coord.exists(this.world)) {
                        final Block block = coord.getBlock((IBlockAccess)this.world);
                        if (this.checkID(block)) {
                            final ItemStack blockStack = block.getPickBlock(coord.getBlockState((IBlockAccess)this.world), this.rayTraceResult, this.world, coord.getPos(), this.player);
                            if (ItemHandlerHelper.canItemStacksStack(this.stack, blockStack) || (block == this.startBlock && this.isWood && coord.getBlockMeta((IBlockAccess)this.world) % 4 == this.stack.func_77952_i() % 4)) {
                                this.loop(coord);
                            }
                        }
                    }
                }
            }
        }
        
        public Set<Coord4D> calc() {
            this.loop(this.location);
            return this.found;
        }
        
        public boolean checkID(final Block b) {
            final Block origBlock = this.location.getBlock((IBlockAccess)this.world);
            final List<Block> ignored = Finder.ignoreBlocks.get(origBlock);
            return (ignored == null) ? (b == origBlock) : ignored.contains(b);
        }
        
        static {
            (Finder.ignoreBlocks = new HashMap<Block, List<Block>>()).put(Blocks.field_150450_ax, Arrays.asList(Blocks.field_150450_ax, Blocks.field_150439_ay));
            Finder.ignoreBlocks.put(Blocks.field_150439_ay, Arrays.asList(Blocks.field_150450_ax, Blocks.field_150439_ay));
        }
    }
    
    @FunctionalInterface
    interface ItemUseConsumer
    {
        EnumActionResult use(final ItemStack p0, final EntityPlayer p1, final World p2, final BlockPos p3, final EnumFacing p4);
    }
}
