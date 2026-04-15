// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import WayofTime.bloodmagic.soul.IDemonWillGem;
import WayofTime.bloodmagic.soul.IDemonWill;
import net.minecraftforge.items.ItemHandlerHelper;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.common.MinecraftForge;
import WayofTime.bloodmagic.api.event.BloodMagicCraftedEvent;
import WayofTime.bloodmagic.api.impl.recipe.RecipeTartaricForge;
import java.util.List;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.item.ItemStack;
import java.util.ArrayList;
import WayofTime.bloodmagic.demonAura.WorldDemonWillHandler;
import WayofTime.bloodmagic.soul.EnumDemonWillType;
import net.minecraft.nbt.NBTTagCompound;
import WayofTime.bloodmagic.soul.IDemonWillConduit;
import net.minecraft.util.ITickable;

public class TileSoulForge extends TileInventory implements ITickable, IDemonWillConduit
{
    public static final int ticksRequired = 100;
    public static final double worldWillTransferRate = 1.0;
    public static final int soulSlot = 4;
    public static final int outputSlot = 5;
    public int burnTime;
    
    public TileSoulForge() {
        super(6, "soulForge");
        this.burnTime = 0;
    }
    
    @Override
    public void deserialize(final NBTTagCompound tag) {
        super.deserialize(tag);
        this.burnTime = tag.func_74762_e("burnTime");
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tag) {
        super.serialize(tag);
        tag.func_74768_a("burnTime", this.burnTime);
        return tag;
    }
    
    public void func_73660_a() {
        if (!this.func_145831_w().field_72995_K) {
            for (final EnumDemonWillType type : EnumDemonWillType.values()) {
                final double willInWorld = WorldDemonWillHandler.getCurrentWill(this.func_145831_w(), this.field_174879_c, type);
                double filled = Math.min(willInWorld, 1.0);
                if (filled > 0.0) {
                    filled = this.fillDemonWill(type, filled, false);
                    filled = WorldDemonWillHandler.drainWill(this.func_145831_w(), this.field_174879_c, type, filled, false);
                    if (filled > 0.0) {
                        this.fillDemonWill(type, filled, true);
                        WorldDemonWillHandler.drainWill(this.func_145831_w(), this.field_174879_c, type, filled, true);
                    }
                }
            }
        }
        if (!this.hasSoulGemOrSoul()) {
            this.burnTime = 0;
            return;
        }
        final double soulsInGem = this.getWill(EnumDemonWillType.DEFAULT);
        final List<ItemStack> inputList = new ArrayList<ItemStack>();
        for (int i = 0; i < 4; ++i) {
            if (!this.func_70301_a(i).func_190926_b()) {
                inputList.add(this.func_70301_a(i));
            }
        }
        final RecipeTartaricForge recipe = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getTartaricForge(inputList);
        if (recipe != null && (soulsInGem >= recipe.getMinimumSouls() || this.burnTime > 0)) {
            if (this.canCraft(recipe)) {
                ++this.burnTime;
                if (this.burnTime == 100) {
                    if (!this.func_145831_w().field_72995_K) {
                        final double requiredSouls = recipe.getSoulDrain();
                        if (requiredSouls > 0.0 && !this.func_145831_w().field_72995_K && soulsInGem >= recipe.getMinimumSouls()) {
                            this.consumeSouls(EnumDemonWillType.DEFAULT, requiredSouls);
                        }
                        if (!this.func_145831_w().field_72995_K && soulsInGem >= recipe.getMinimumSouls()) {
                            this.craftItem(recipe);
                        }
                    }
                    this.burnTime = 0;
                }
                else if (this.burnTime > 110) {
                    this.burnTime = 0;
                }
            }
            else {
                this.burnTime = 0;
            }
        }
        else {
            this.burnTime = 0;
        }
    }
    
    public double getProgressForGui() {
        return this.burnTime / 100.0;
    }
    
    private boolean canCraft(final RecipeTartaricForge recipe) {
        if (recipe == null) {
            return false;
        }
        final ItemStack currentOutputStack = this.func_70301_a(5);
        if (recipe.getOutput().func_190926_b()) {
            return false;
        }
        if (currentOutputStack.func_190926_b()) {
            return true;
        }
        if (!currentOutputStack.func_77969_a(recipe.getOutput())) {
            return false;
        }
        final int result = currentOutputStack.func_190916_E() + recipe.getOutput().func_190916_E();
        return result <= this.func_70297_j_() && result <= currentOutputStack.func_77976_d();
    }
    
    public void craftItem(final RecipeTartaricForge recipe) {
        if (this.canCraft(recipe)) {
            final ItemStack currentOutputStack = this.func_70301_a(5);
            final List<ItemStack> inputList = new ArrayList<ItemStack>();
            for (int i = 0; i < 4; ++i) {
                if (!this.func_70301_a(i).func_190926_b()) {
                    inputList.add(this.func_70301_a(i).func_77946_l());
                }
            }
            final BloodMagicCraftedEvent.SoulForge event = new BloodMagicCraftedEvent.SoulForge(recipe.getOutput().func_77946_l(), inputList.toArray(new ItemStack[0]));
            MinecraftForge.EVENT_BUS.post((Event)event);
            if (currentOutputStack.func_190926_b()) {
                this.func_70299_a(5, event.getOutput());
            }
            else if (ItemHandlerHelper.canItemStacksStack(currentOutputStack, event.getOutput())) {
                currentOutputStack.func_190917_f(event.getOutput().func_190916_E());
            }
            this.consumeInventory();
        }
    }
    
    public boolean hasSoulGemOrSoul() {
        final ItemStack soulStack = this.func_70301_a(4);
        return !soulStack.func_190926_b() && (soulStack.func_77973_b() instanceof IDemonWill || soulStack.func_77973_b() instanceof IDemonWillGem);
    }
    
    public double getWill(final EnumDemonWillType type) {
        final ItemStack soulStack = this.func_70301_a(4);
        if (soulStack != null) {
            if (soulStack.func_77973_b() instanceof IDemonWill && ((IDemonWill)soulStack.func_77973_b()).getType(soulStack) == type) {
                final IDemonWill soul = (IDemonWill)soulStack.func_77973_b();
                return soul.getWill(type, soulStack);
            }
            if (soulStack.func_77973_b() instanceof IDemonWillGem) {
                final IDemonWillGem soul2 = (IDemonWillGem)soulStack.func_77973_b();
                return soul2.getWill(type, soulStack);
            }
        }
        return 0.0;
    }
    
    public double consumeSouls(final EnumDemonWillType type, final double requested) {
        final ItemStack soulStack = this.func_70301_a(4);
        if (soulStack != null) {
            if (soulStack.func_77973_b() instanceof IDemonWill && ((IDemonWill)soulStack.func_77973_b()).getType(soulStack) == type) {
                final IDemonWill soul = (IDemonWill)soulStack.func_77973_b();
                final double souls = soul.drainWill(type, soulStack, requested);
                if (soul.getWill(type, soulStack) <= 0.0) {
                    this.func_70299_a(4, ItemStack.field_190927_a);
                }
                return souls;
            }
            if (soulStack.func_77973_b() instanceof IDemonWillGem) {
                final IDemonWillGem soul2 = (IDemonWillGem)soulStack.func_77973_b();
                return soul2.drainWill(type, soulStack, requested, true);
            }
        }
        return 0.0;
    }
    
    public void consumeInventory() {
        for (int i = 0; i < 4; ++i) {
            final ItemStack inputStack = this.func_70301_a(i);
            if (!inputStack.func_190926_b()) {
                if (inputStack.func_77973_b().hasContainerItem(inputStack)) {
                    this.func_70299_a(i, inputStack.func_77973_b().getContainerItem(inputStack));
                }
                else {
                    inputStack.func_190918_g(1);
                    if (inputStack.func_190926_b()) {
                        this.func_70299_a(i, ItemStack.field_190927_a);
                    }
                }
            }
        }
    }
    
    public int getWeight() {
        return 50;
    }
    
    public double fillDemonWill(final EnumDemonWillType type, final double amount, final boolean doFill) {
        if (amount <= 0.0) {
            return 0.0;
        }
        if (!this.canFill(type)) {
            return 0.0;
        }
        final ItemStack stack = this.func_70301_a(4);
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IDemonWillGem)) {
            return 0.0;
        }
        final IDemonWillGem willGem = (IDemonWillGem)stack.func_77973_b();
        return willGem.fillWill(type, stack, amount, doFill);
    }
    
    public double drainDemonWill(final EnumDemonWillType type, final double amount, final boolean doDrain) {
        final ItemStack stack = this.func_70301_a(4);
        if (stack.func_190926_b() || !(stack.func_77973_b() instanceof IDemonWillGem)) {
            return 0.0;
        }
        final IDemonWillGem willGem = (IDemonWillGem)stack.func_77973_b();
        double drained = amount;
        final double current = willGem.getWill(type, stack);
        if (current < drained) {
            drained = current;
        }
        if (doDrain) {
            drained = willGem.drainWill(type, stack, drained, true);
        }
        return drained;
    }
    
    public boolean canFill(final EnumDemonWillType type) {
        return true;
    }
    
    public boolean canDrain(final EnumDemonWillType type) {
        return true;
    }
    
    public double getCurrentWill(final EnumDemonWillType type) {
        return 0.0;
    }
}
