// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.ritual.types;

import WayofTime.bloodmagic.ritual.EnumRuneType;
import WayofTime.bloodmagic.ritual.RitualComponent;
import java.util.function.Consumer;
import net.minecraft.entity.item.EntityItemFrame;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.Vec3i;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.livingArmour.LivingArmourUpgrade;
import WayofTime.bloodmagic.recipe.LivingArmourDowngradeRecipe;
import net.minecraftforge.items.IItemHandler;
import net.minecraft.tileentity.TileEntity;
import java.util.List;
import java.util.Iterator;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.effect.EntityLightningBolt;
import WayofTime.bloodmagic.item.armour.ItemLivingArmour;
import net.minecraft.inventory.EntityEquipmentSlot;
import WayofTime.bloodmagic.livingArmour.LivingArmour;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import WayofTime.bloodmagic.util.Utils;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.util.ChatUtil;
import net.minecraft.util.text.ITextComponent;
import WayofTime.bloodmagic.core.registry.LivingArmourDowngradeRecipeRegistry;
import net.minecraft.entity.player.EntityPlayer;
import WayofTime.bloodmagic.ritual.IMasterRitualStone;
import WayofTime.bloodmagic.ritual.AreaDescriptor;
import net.minecraft.util.math.BlockPos;
import WayofTime.bloodmagic.ritual.RitualRegister;
import WayofTime.bloodmagic.ritual.Ritual;

@RitualRegister("armour_downgrade")
public class RitualLivingArmourDowngrade extends Ritual
{
    public static final String DOWNGRADE_RANGE = "containmentRange";
    private int internalTimer;
    
    public RitualLivingArmourDowngrade() {
        super("ritualDowngrade", 2, 10000, "ritual.bloodmagic.downgradeRitual");
        this.internalTimer = 0;
        this.addBlockRange("containmentRange", new AreaDescriptor.Rectangle(new BlockPos(-3, 0, -3), 7));
    }
    
    @Override
    public void performRitual(final IMasterRitualStone masterRitualStone) {
        final World world = masterRitualStone.getWorldObj();
        final int currentEssence = masterRitualStone.getOwnerNetwork().getCurrentEssence();
        if (currentEssence < this.getRefreshCost()) {
            masterRitualStone.getOwnerNetwork().causeNausea();
            return;
        }
        final BlockPos masterPos = masterRitualStone.getBlockPos();
        final AreaDescriptor downgradeRange = masterRitualStone.getBlockRange("containmentRange");
        final boolean isActivatorPresent = false;
        for (final EntityPlayer player : world.func_72872_a((Class)EntityPlayer.class, downgradeRange.getAABB(masterRitualStone.getBlockPos()))) {
            if (player.func_146103_bH().getId().equals(masterRitualStone.getOwner())) {
                final ItemStack keyStack = this.getStackFromItemFrame(world, masterPos, masterRitualStone.getDirection());
                if (keyStack.func_190926_b()) {
                    return;
                }
                final List<ITextComponent> textList = LivingArmourDowngradeRecipeRegistry.getDialogForProcessTick(keyStack, this.internalTimer);
                if (textList != null) {
                    ChatUtil.sendChat(player, (ITextComponent[])textList.toArray(new ITextComponent[textList.size()]));
                }
                ++this.internalTimer;
                if (player.func_70093_af()) {
                    final double distance2 = masterPos.func_177972_a(EnumFacing.UP).func_177957_d(player.field_70165_t, player.field_70163_u, player.field_70161_v);
                    if (distance2 > 1.0) {
                        return;
                    }
                    final BlockPos chestPos = masterPos.func_177967_a(masterRitualStone.getDirection(), 2).func_177972_a(EnumFacing.UP);
                    final TileEntity tile = world.func_175625_s(chestPos);
                    if (tile == null) {
                        return;
                    }
                    final IItemHandler inv = Utils.getInventory(tile, null);
                    if (inv != null) {
                        final List<ItemStack> recipeList = new ArrayList<ItemStack>();
                        for (int i = 0; i < inv.getSlots(); ++i) {
                            final ItemStack invStack = inv.getStackInSlot(i);
                            if (!invStack.func_190926_b()) {
                                recipeList.add(invStack);
                            }
                        }
                        final LivingArmourDowngradeRecipe recipe = LivingArmourDowngradeRecipeRegistry.getMatchingRecipe(keyStack, recipeList, world, masterPos);
                        if (recipe != null) {
                            final LivingArmourUpgrade upgrade = recipe.getRecipeOutput();
                            if (LivingArmour.hasFullSet(player)) {
                                final ItemStack chestStack = player.func_184582_a(EntityEquipmentSlot.CHEST);
                                final LivingArmour armour = ItemLivingArmour.getLivingArmour(chestStack);
                                if (armour != null && armour.canApplyUpgrade(player, upgrade) && armour.upgradeArmour(player, upgrade)) {
                                    ItemLivingArmour.setLivingArmour(chestStack, armour);
                                    recipe.consumeInventory(inv);
                                    final EntityLightningBolt lightning = new EntityLightningBolt(world, (double)chestPos.func_177958_n(), (double)chestPos.func_177956_o(), (double)chestPos.func_177952_p(), true);
                                    world.func_72838_d((Entity)lightning);
                                    masterRitualStone.setActive(false);
                                }
                            }
                        }
                    }
                }
                return;
            }
        }
        if (!isActivatorPresent) {
            this.internalTimer = 0;
        }
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound tag) {
        super.readFromNBT(tag);
        this.internalTimer = tag.func_74762_e("internalTimer");
    }
    
    @Override
    public void writeToNBT(final NBTTagCompound tag) {
        super.writeToNBT(tag);
        tag.func_74768_a("internalTimer", this.internalTimer);
    }
    
    public ItemStack getStackFromItemFrame(final World world, final BlockPos masterPos, final EnumFacing direction) {
        BlockPos offsetPos = new BlockPos(0, 3, 0);
        offsetPos = offsetPos.func_177967_a(direction, 2);
        final AxisAlignedBB bb = new AxisAlignedBB(masterPos.func_177971_a((Vec3i)offsetPos));
        final List<EntityItemFrame> frames = world.func_72872_a((Class)EntityItemFrame.class, bb);
        for (final EntityItemFrame frame : frames) {
            if (!frame.func_82335_i().func_190926_b()) {
                return frame.func_82335_i();
            }
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public int getRefreshTime() {
        return 1;
    }
    
    @Override
    public int getRefreshCost() {
        return 0;
    }
    
    @Override
    public void gatherComponents(final Consumer<RitualComponent> components) {
        this.addRune(components, 0, 0, -1, EnumRuneType.AIR);
        this.addRune(components, 0, 0, -2, EnumRuneType.DUSK);
        this.addRune(components, 0, 1, -3, EnumRuneType.DUSK);
        this.addRune(components, 0, 2, -3, EnumRuneType.BLANK);
        this.addRune(components, 0, 3, -3, EnumRuneType.BLANK);
        this.addRune(components, 0, 1, -4, EnumRuneType.FIRE);
        for (int i = 1; i <= 3; ++i) {
            this.addRune(components, 0, 0, i, EnumRuneType.AIR);
        }
        for (int sgn = -1; sgn <= 1; sgn += 2) {
            this.addRune(components, sgn, 0, 4, EnumRuneType.AIR);
            this.addRune(components, sgn * 2, 0, 2, EnumRuneType.AIR);
            this.addRune(components, sgn * 3, 0, 2, EnumRuneType.AIR);
            this.addRune(components, sgn * 3, 0, 3, EnumRuneType.AIR);
            this.addRune(components, sgn, 0, 0, EnumRuneType.EARTH);
            this.addRune(components, sgn, 0, 1, EnumRuneType.EARTH);
            this.addRune(components, sgn * 2, 0, -1, EnumRuneType.FIRE);
            this.addRune(components, sgn * 2, 0, -2, EnumRuneType.FIRE);
            this.addRune(components, sgn * 3, 0, -2, EnumRuneType.FIRE);
            this.addRune(components, sgn * 3, 0, -3, EnumRuneType.FIRE);
            this.addRune(components, sgn * 3, 0, -4, EnumRuneType.FIRE);
            this.addRune(components, sgn, 1, -1, EnumRuneType.AIR);
            this.addRune(components, sgn, 1, -2, EnumRuneType.AIR);
            this.addRune(components, sgn, 1, -4, EnumRuneType.FIRE);
            this.addRune(components, sgn * 2, 1, -4, EnumRuneType.FIRE);
            this.addRune(components, sgn, 0, -3, EnumRuneType.EARTH);
            this.addRune(components, sgn, 0, -4, EnumRuneType.EARTH);
            this.addRune(components, sgn, 0, -5, EnumRuneType.EARTH);
            this.addRune(components, sgn, 1, -5, EnumRuneType.EARTH);
            this.addRune(components, sgn, 2, -5, EnumRuneType.EARTH);
            this.addRune(components, sgn, 3, -5, EnumRuneType.EARTH);
            this.addRune(components, sgn, 3, -4, EnumRuneType.EARTH);
        }
    }
    
    @Override
    public Ritual getNewCopy() {
        return new RitualLivingArmourDowngrade();
    }
}
