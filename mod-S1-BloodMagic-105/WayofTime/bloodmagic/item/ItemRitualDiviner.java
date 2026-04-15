// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.item;

import net.minecraft.util.EnumParticleTypes;
import java.util.Collections;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.util.text.TextComponentTranslation;
import javax.annotation.Nonnull;
import it.unimi.dsi.fastutil.ints.Int2ObjectMap;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.math.RayTraceResult;
import net.minecraft.util.ActionResult;
import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.util.Utils;
import java.util.Collection;
import java.util.Arrays;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import org.lwjgl.input.Keyboard;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.item.ItemBlock;
import WayofTime.bloodmagic.util.handler.event.ClientHandler;
import net.minecraft.block.Block;
import net.minecraft.block.state.IBlockState;
import java.util.Iterator;
import java.util.List;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.core.RegistrarBloodMagicBlocks;
import net.minecraft.world.IBlockAccess;
import WayofTime.bloodmagic.util.helper.RitualHelper;
import net.minecraft.util.math.Vec3i;
import WayofTime.bloodmagic.ritual.RitualComponent;
import com.google.common.collect.Lists;
import WayofTime.bloodmagic.tile.TileMasterRitualStone;
import net.minecraft.util.EnumActionResult;
import net.minecraft.util.EnumFacing;
import net.minecraft.util.EnumHand;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.NonNullList;
import net.minecraft.creativetab.CreativeTabs;
import WayofTime.bloodmagic.ritual.Ritual;
import WayofTime.bloodmagic.util.helper.TextHelper;
import com.google.common.base.Strings;
import net.minecraft.item.ItemStack;
import WayofTime.bloodmagic.BloodMagic;
import WayofTime.bloodmagic.client.IVariantProvider;
import net.minecraft.item.Item;

public class ItemRitualDiviner extends Item implements IVariantProvider
{
    public static final String tooltipBase = "tooltip.bloodmagic.diviner.";
    public static String[] names;
    
    public ItemRitualDiviner() {
        this.func_77655_b("bloodmagic.ritualDiviner");
        this.func_77637_a(BloodMagic.TAB_BM);
        this.func_77627_a(true);
        this.func_77625_d(1);
    }
    
    public String func_77667_c(final ItemStack stack) {
        return super.func_77667_c(stack) + ItemRitualDiviner.names[stack.func_77952_i()];
    }
    
    public String getHighlightTip(final ItemStack stack, final String displayName) {
        if (Strings.isNullOrEmpty(this.getCurrentRitual(stack))) {
            return displayName;
        }
        final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(this.getCurrentRitual(stack));
        if (ritual == null) {
            return displayName;
        }
        return displayName + ": " + TextHelper.localize(ritual.getTranslationKey(), new Object[0]);
    }
    
    @SideOnly(Side.CLIENT)
    public void func_150895_a(final CreativeTabs creativeTab, final NonNullList<ItemStack> list) {
        if (!this.func_194125_a(creativeTab)) {
            return;
        }
        for (int i = 0; i < ItemRitualDiviner.names.length; ++i) {
            list.add((Object)new ItemStack((Item)this, 1, i));
        }
    }
    
    public EnumActionResult func_180614_a(final EntityPlayer player, final World world, final BlockPos pos, final EnumHand hand, final EnumFacing facing, final float hitX, final float hitY, final float hitZ) {
        final ItemStack stack = player.func_184586_b(hand);
        if (player.func_70093_af()) {
            if (world.field_72995_K) {
                this.trySetDisplayedRitual(stack, world, pos);
            }
            return EnumActionResult.SUCCESS;
        }
        if (this.addRuneToRitual(stack, world, pos, player)) {
            if (world.field_72995_K) {
                spawnParticles(world, pos.func_177984_a(), 15);
            }
            return EnumActionResult.SUCCESS;
        }
        return EnumActionResult.PASS;
    }
    
    public boolean addRuneToRitual(final ItemStack stack, final World world, final BlockPos pos, final EntityPlayer player) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileMasterRitualStone) {
            final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(this.getCurrentRitual(stack));
            if (ritual != null) {
                final EnumFacing direction = this.getDirection(stack);
                final List<RitualComponent> components = Lists.newArrayList();
                ritual.gatherComponents(components::add);
                for (final RitualComponent component : components) {
                    if (!this.canPlaceRitualStone(component.getRuneType(), stack)) {
                        return false;
                    }
                    final BlockPos offset = component.getOffset(direction);
                    final BlockPos newPos = pos.func_177971_a((Vec3i)offset);
                    final IBlockState state = world.func_180495_p(newPos);
                    final Block block = state.func_177230_c();
                    if (RitualHelper.isRune(world, newPos)) {
                        if (!RitualHelper.isRuneType(world, newPos, component.getRuneType())) {
                            RitualHelper.setRuneType(world, newPos, component.getRuneType());
                            return true;
                        }
                        if (!world.field_72995_K) {
                            continue;
                        }
                        this.undisplayHologram();
                    }
                    else {
                        if (!block.isAir(state, (IBlockAccess)world, newPos) && !block.func_176200_f((IBlockAccess)world, newPos)) {
                            return false;
                        }
                        if (!this.consumeStone(stack, world, player)) {
                            return false;
                        }
                        final int meta = component.getRuneType().ordinal();
                        final IBlockState newState = RegistrarBloodMagicBlocks.RITUAL_STONE.func_176203_a(meta);
                        world.func_175656_a(newPos, newState);
                        return true;
                    }
                }
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void trySetDisplayedRitual(final ItemStack itemStack, final World world, final BlockPos pos) {
        final TileEntity tile = world.func_175625_s(pos);
        if (tile instanceof TileMasterRitualStone) {
            final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(this.getCurrentRitual(itemStack));
            final TileMasterRitualStone masterRitualStone = (TileMasterRitualStone)tile;
            if (ritual != null) {
                final EnumFacing direction = this.getDirection(itemStack);
                ClientHandler.setRitualHolo(masterRitualStone, ritual, direction, true);
            }
        }
    }
    
    @SideOnly(Side.CLIENT)
    public void undisplayHologram() {
        ClientHandler.setRitualHoloToNull();
    }
    
    public boolean consumeStone(final ItemStack stack, final World world, final EntityPlayer player) {
        if (player.field_71075_bZ.field_75098_d) {
            return true;
        }
        final NonNullList<ItemStack> inventory = (NonNullList<ItemStack>)player.field_71071_by.field_70462_a;
        for (final ItemStack newStack : inventory) {
            if (newStack.func_190926_b()) {
                continue;
            }
            final Item item = newStack.func_77973_b();
            if (!(item instanceof ItemBlock)) {
                continue;
            }
            final Block block = ((ItemBlock)item).func_179223_d();
            if (block == RegistrarBloodMagicBlocks.RITUAL_STONE) {
                newStack.func_190918_g(1);
                return true;
            }
        }
        return false;
    }
    
    @SideOnly(Side.CLIENT)
    public void func_77624_a(final ItemStack stack, final World world, final List<String> tooltip, final ITooltipFlag flag) {
        if (!stack.func_77942_o()) {
            return;
        }
        final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(this.getCurrentRitual(stack));
        if (ritual != null) {
            tooltip.add(TextHelper.localize("tooltip.bloodmagic.diviner.currentRitual", TextHelper.localize(ritual.getTranslationKey(), new Object[0])));
            final boolean sneaking = Keyboard.isKeyDown(54) || Keyboard.isKeyDown(42);
            final boolean extraInfo = sneaking && Keyboard.isKeyDown(50);
            if (extraInfo) {
                tooltip.add("");
                for (final EnumDemonWillType type : EnumDemonWillType.values()) {
                    if (TextHelper.canTranslate(ritual.getTranslationKey() + "." + type.func_176610_l().toLowerCase() + ".info")) {
                        tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect(ritual.getTranslationKey() + "." + type.func_176610_l().toLowerCase() + ".info", new Object[0]))));
                    }
                }
            }
            else if (sneaking) {
                tooltip.add(TextHelper.localize("tooltip.bloodmagic.diviner.currentDirection", Utils.toFancyCasing(this.getDirection(stack).func_176610_l())));
                tooltip.add("");
                final List<RitualComponent> components = Lists.newArrayList();
                ritual.gatherComponents(components::add);
                int blankRunes = 0;
                int airRunes = 0;
                int waterRunes = 0;
                int fireRunes = 0;
                int earthRunes = 0;
                int duskRunes = 0;
                int dawnRunes = 0;
                final int totalRunes = components.size();
                for (final RitualComponent component : components) {
                    switch (component.getRuneType()) {
                        case BLANK: {
                            ++blankRunes;
                            continue;
                        }
                        case AIR: {
                            ++airRunes;
                            continue;
                        }
                        case EARTH: {
                            ++earthRunes;
                            continue;
                        }
                        case FIRE: {
                            ++fireRunes;
                            continue;
                        }
                        case WATER: {
                            ++waterRunes;
                            continue;
                        }
                        case DUSK: {
                            ++duskRunes;
                            continue;
                        }
                        case DAWN: {
                            ++dawnRunes;
                            continue;
                        }
                    }
                }
                if (blankRunes > 0) {
                    tooltip.add(EnumRuneType.BLANK.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.blankRune", blankRunes));
                }
                if (waterRunes > 0) {
                    tooltip.add(EnumRuneType.WATER.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.waterRune", waterRunes));
                }
                if (airRunes > 0) {
                    tooltip.add(EnumRuneType.AIR.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.airRune", airRunes));
                }
                if (fireRunes > 0) {
                    tooltip.add(EnumRuneType.FIRE.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.fireRune", fireRunes));
                }
                if (earthRunes > 0) {
                    tooltip.add(EnumRuneType.EARTH.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.earthRune", earthRunes));
                }
                if (duskRunes > 0) {
                    tooltip.add(EnumRuneType.DUSK.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.duskRune", duskRunes));
                }
                if (dawnRunes > 0) {
                    tooltip.add(EnumRuneType.DAWN.colorCode + TextHelper.localize("tooltip.bloodmagic.diviner.dawnRune", dawnRunes));
                }
                tooltip.add("");
                tooltip.add(TextHelper.localize("tooltip.bloodmagic.diviner.totalRune", totalRunes));
            }
            else {
                tooltip.add("");
                if (TextHelper.canTranslate(ritual.getTranslationKey() + ".info")) {
                    tooltip.addAll(Arrays.asList(TextHelper.cutLongString(TextHelper.localizeEffect(ritual.getTranslationKey() + ".info", new Object[0]))));
                    tooltip.add("");
                }
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.diviner.extraInfo", new Object[0]));
                tooltip.add(TextHelper.localizeEffect("tooltip.bloodmagic.diviner.extraExtraInfo", new Object[0]));
            }
        }
    }
    
    public ActionResult<ItemStack> func_77659_a(final World world, final EntityPlayer player, final EnumHand hand) {
        final ItemStack stack = player.func_184586_b(hand);
        final RayTraceResult ray = this.func_77621_a(world, player, false);
        if (ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK) {
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
        }
        if (player.func_70093_af()) {
            if (!world.field_72995_K) {
                this.cycleRitual(stack, player, false);
            }
            return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.SUCCESS, (Object)stack);
        }
        return (ActionResult<ItemStack>)new ActionResult(EnumActionResult.PASS, (Object)stack);
    }
    
    public boolean onEntitySwing(final EntityLivingBase entityLiving, final ItemStack stack) {
        if (!entityLiving.field_70170_p.field_72995_K && entityLiving instanceof EntityPlayer) {
            final EntityPlayer player = (EntityPlayer)entityLiving;
            final RayTraceResult ray = this.func_77621_a(player.func_130014_f_(), player, false);
            if (ray != null && ray.field_72313_a == RayTraceResult.Type.BLOCK) {
                return false;
            }
            if (!player.field_82175_bq) {
                if (player.func_70093_af()) {
                    this.cycleRitual(stack, player, true);
                }
                else {
                    this.cycleDirection(stack, player);
                }
            }
        }
        return false;
    }
    
    public void gatherVariants(@Nonnull final Int2ObjectMap<String> variants) {
        variants.put(0, (Object)"type=basic");
        variants.put(1, (Object)"type=dusk");
        variants.put(2, (Object)"type=dawn");
    }
    
    public void cycleDirection(final ItemStack stack, final EntityPlayer player) {
        final EnumFacing direction = this.getDirection(stack);
        EnumFacing newDirection = null;
        switch (direction) {
            case NORTH: {
                newDirection = EnumFacing.EAST;
                break;
            }
            case EAST: {
                newDirection = EnumFacing.SOUTH;
                break;
            }
            case SOUTH: {
                newDirection = EnumFacing.WEST;
                break;
            }
            case WEST: {
                newDirection = EnumFacing.NORTH;
                break;
            }
            default: {
                newDirection = EnumFacing.NORTH;
                break;
            }
        }
        this.setDirection(stack, newDirection);
        this.notifyDirectionChange(newDirection, player);
    }
    
    public void notifyDirectionChange(final EnumFacing direction, final EntityPlayer player) {
        player.func_146105_b((ITextComponent)new TextComponentTranslation("tooltip.bloodmagic.diviner.currentDirection", new Object[] { Utils.toFancyCasing(direction.name()) }), true);
    }
    
    public void setDirection(final ItemStack stack, final EnumFacing direction) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74768_a("direction", direction.func_176745_a());
    }
    
    public EnumFacing getDirection(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
            return EnumFacing.NORTH;
        }
        final NBTTagCompound tag = stack.func_77978_p();
        final int dir = tag.func_74762_e("direction");
        if (dir == 0) {
            return EnumFacing.NORTH;
        }
        return EnumFacing.field_82609_l[tag.func_74762_e("direction")];
    }
    
    public void cycleRitual(final ItemStack stack, final EntityPlayer player, final boolean reverse) {
        final String key = this.getCurrentRitual(stack);
        List<Ritual> rituals = BloodMagic.RITUAL_MANAGER.getSortedRituals();
        if (reverse) {
            Collections.reverse(rituals = Lists.newArrayList((Iterable)rituals));
        }
        String firstId = "";
        boolean foundId = false;
        boolean foundFirst = false;
        for (final Ritual ritual : rituals) {
            final String id = BloodMagic.RITUAL_MANAGER.getId(ritual);
            if (BloodMagic.RITUAL_MANAGER.enabled(id, false)) {
                if (!this.canDivinerPerformRitual(stack, ritual)) {
                    continue;
                }
                if (!foundFirst) {
                    firstId = id;
                    foundFirst = true;
                }
                if (foundId) {
                    this.setCurrentRitual(stack, id);
                    this.notifyRitualChange(id, player);
                    return;
                }
                if (!id.equals(key)) {
                    continue;
                }
                foundId = true;
            }
        }
        if (foundFirst) {
            this.setCurrentRitual(stack, firstId);
            this.notifyRitualChange(firstId, player);
        }
    }
    
    public boolean canDivinerPerformRitual(final ItemStack stack, final Ritual ritual) {
        if (ritual == null) {
            return false;
        }
        final List<RitualComponent> components = Lists.newArrayList();
        ritual.gatherComponents(components::add);
        for (final RitualComponent component : components) {
            if (!this.canPlaceRitualStone(component.getRuneType(), stack)) {
                return false;
            }
        }
        return true;
    }
    
    public void notifyRitualChange(final String key, final EntityPlayer player) {
        final Ritual ritual = BloodMagic.RITUAL_MANAGER.getRitual(key);
        if (ritual != null) {
            player.func_146105_b((ITextComponent)new TextComponentTranslation(ritual.getTranslationKey(), new Object[0]), true);
        }
    }
    
    public void setCurrentRitual(final ItemStack stack, final String key) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = stack.func_77978_p();
        tag.func_74778_a("current_ritual", key);
    }
    
    public String getCurrentRitual(final ItemStack stack) {
        if (!stack.func_77942_o()) {
            stack.func_77982_d(new NBTTagCompound());
        }
        final NBTTagCompound tag = stack.func_77978_p();
        return tag.func_74779_i("current_ritual");
    }
    
    public boolean canPlaceRitualStone(final EnumRuneType rune, final ItemStack stack) {
        final int meta = stack.func_77952_i();
        switch (rune) {
            case BLANK:
            case AIR:
            case EARTH:
            case FIRE:
            case WATER: {
                return true;
            }
            case DUSK: {
                return meta >= 1;
            }
            case DAWN: {
                return meta >= 2;
            }
            default: {
                return false;
            }
        }
    }
    
    public static void spawnParticles(final World worldIn, final BlockPos pos, final int amount) {
        final IBlockState state = worldIn.func_180495_p(pos);
        final Block block = worldIn.func_180495_p(pos).func_177230_c();
        if (block.isAir(state, (IBlockAccess)worldIn, pos)) {
            for (int i = 0; i < amount; ++i) {
                final double d0 = ItemRitualDiviner.field_77697_d.nextGaussian() * 0.02;
                final double d2 = ItemRitualDiviner.field_77697_d.nextGaussian() * 0.02;
                final double d3 = ItemRitualDiviner.field_77697_d.nextGaussian() * 0.02;
                worldIn.func_175688_a(EnumParticleTypes.VILLAGER_HAPPY, (double)(pos.func_177958_n() + ItemRitualDiviner.field_77697_d.nextFloat()), pos.func_177956_o() + (double)ItemRitualDiviner.field_77697_d.nextFloat(), (double)(pos.func_177952_p() + ItemRitualDiviner.field_77697_d.nextFloat()), d0, d2, d3, new int[0]);
            }
        }
        else {
            for (int i2 = 0; i2 < amount; ++i2) {
                final double d0 = ItemRitualDiviner.field_77697_d.nextGaussian() * 0.02;
                final double d2 = ItemRitualDiviner.field_77697_d.nextGaussian() * 0.02;
                final double d3 = ItemRitualDiviner.field_77697_d.nextGaussian() * 0.02;
                worldIn.func_175688_a(EnumParticleTypes.VILLAGER_HAPPY, (double)(pos.func_177958_n() + ItemRitualDiviner.field_77697_d.nextFloat()), pos.func_177956_o() + ItemRitualDiviner.field_77697_d.nextFloat() * 1.0, (double)(pos.func_177952_p() + ItemRitualDiviner.field_77697_d.nextFloat()), d0, d2, d3, new int[0]);
            }
        }
    }
    
    static {
        ItemRitualDiviner.names = new String[] { "normal", "dusk", "dawn" };
    }
}
