// 
// Decompiled by Procyon v0.6.0
// 

package binnie.core.machines.inventory;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import java.util.Random;
import net.minecraft.world.World;
import net.minecraft.entity.Entity;
import net.minecraft.entity.item.EntityItem;
import javax.annotation.Nullable;
import java.util.Arrays;
import net.minecraft.util.ResourceLocation;
import binnie.core.util.NBTUtil;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Iterator;
import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.item.ItemStack;
import java.util.LinkedHashMap;
import binnie.core.machines.IMachine;
import net.minecraft.util.EnumFacing;
import java.util.Map;

public class ComponentInventorySlots extends ComponentInventory implements IInventoryMachine, IInventorySlots
{
    private static final String INVENTORY_KEY = "inventory";
    private static final String INDEX_KEY = "id";
    private static final float ACCEL = 0.05f;
    private final Map<Integer, InventorySlot> inventory;
    private final Map<EnumFacing, int[]> slotsForFace;
    
    public ComponentInventorySlots(final IMachine machine) {
        super(machine);
        this.inventory = new LinkedHashMap<Integer, InventorySlot>();
        this.slotsForFace = new LinkedHashMap<EnumFacing, int[]>();
    }
    
    @Override
    public ItemStack func_70304_b(final int index) {
        final InventorySlot slot = this.getInternalSlot(index);
        if (slot.isFake()) {
            return ItemStack.field_190927_a;
        }
        final ItemStack content = slot.getItemStack();
        slot.setContent(ItemStack.field_190927_a);
        this.func_70296_d();
        return content;
    }
    
    public ITextComponent func_145748_c_() {
        return (ITextComponent)new TextComponentString("");
    }
    
    @Override
    public int func_70302_i_() {
        int size = 0;
        for (final int index : this.inventory.keySet()) {
            size = Math.max(size, index + 1);
        }
        return size;
    }
    
    @Override
    public ItemStack func_70301_a(final int index) {
        if (this.inventory.containsKey(index)) {
            return this.inventory.get(index).getItemStack();
        }
        return ItemStack.field_190927_a;
    }
    
    @Override
    public ItemStack func_70298_a(final int index, final int amount) {
        final InventorySlot slot = this.getInternalSlot(index);
        final ItemStack stack = slot.decrStackSize(amount);
        if (!stack.func_190926_b()) {
            this.func_70296_d();
        }
        return stack;
    }
    
    @Override
    public void func_70299_a(final int index, final ItemStack itemStack) {
        final InventorySlot slot = this.getInternalSlot(index);
        if (!slot.isFake() && (itemStack.func_190926_b() || slot.isValid(itemStack))) {
            slot.setContent(itemStack);
            this.func_70296_d();
        }
    }
    
    @Override
    public boolean func_191420_l() {
        return this.inventory.isEmpty();
    }
    
    @Override
    public void readFromNBT(final NBTTagCompound compound) {
        super.readFromNBT(compound);
        NBTUtil.readFromList(compound, "inventory", slotNBT -> {
            final int index = slotNBT.func_74762_e("id");
            final InventorySlot slot = this.getInternalSlot(index);
            slot.readFromNBT(slotNBT);
            return;
        });
        this.func_70296_d();
    }
    
    @Override
    public NBTTagCompound writeToNBT(NBTTagCompound compound) {
        compound = super.writeToNBT(compound);
        NBTUtil.writeToList(compound, "inventory", this.inventory, (index, slot) -> {
            final NBTTagCompound slotTag = new NBTTagCompound();
            slotTag.func_74768_a("id", (int)index);
            slot.writeToNBT(slotTag);
            return slotTag;
        });
        return compound;
    }
    
    public final InventorySlot addSlot(final int index, final ResourceLocation unlocLocation) {
        final InventorySlot slot = new InventorySlot(index, unlocLocation);
        this.inventory.put(index, slot);
        return slot;
    }
    
    @Deprecated
    public final InventorySlot addSlot(final int index, final String unlocName) {
        final ResourceLocation unlocLocation = new ResourceLocation("binniecore", "gui.slot." + unlocName);
        return this.addSlot(index, unlocLocation);
    }
    
    public final InventorySlot[] addSlotArray(final int[] indexes, final ResourceLocation unlocalizedName) {
        return Arrays.stream(indexes).mapToObj(index -> this.addSlot(index, unlocalizedName)).toArray(InventorySlot[]::new);
    }
    
    @Deprecated
    public final InventorySlot[] addSlotArray(final int[] indexes, final String unlocalizedName) {
        return Arrays.stream(indexes).mapToObj(index -> this.addSlot(index, unlocalizedName)).toArray(InventorySlot[]::new);
    }
    
    @Nullable
    @Override
    public InventorySlot getSlot(final int index) {
        if (this.inventory.containsKey(index)) {
            return this.inventory.get(index);
        }
        return null;
    }
    
    private InventorySlot getInternalSlot(final int index) {
        return this.inventory.getOrDefault(index, FakeSlot.INSTANCE);
    }
    
    private boolean isReadOnly(final int slot) {
        final InventorySlot iSlot = this.getSlot(slot);
        return iSlot == null || iSlot.isReadOnly();
    }
    
    @Override
    public boolean func_145818_k_() {
        return false;
    }
    
    @Override
    public boolean func_94041_b(final int index, final ItemStack itemStack) {
        final InventorySlot slot = this.getSlot(index);
        return slot != null && slot.isValid(itemStack) && !this.isReadOnly(index);
    }
    
    @Override
    public void onDestruction() {
        final IMachine machine = this.getMachine();
        final World world = machine.getWorld();
        final Random rand = world.field_73012_v;
        final BlockPos pos = machine.getTileEntity().func_174877_v();
        for (final InventorySlot slot : this.inventory.values()) {
            final ItemStack stack = slot.getItemStack();
            if (!slot.isRecipe()) {
                if (stack.func_190926_b()) {
                    continue;
                }
                final float xOffset = rand.nextFloat() * 0.8f + 0.1f;
                final float yOffset = rand.nextFloat() * 0.8f + 0.1f;
                final float zOffset = rand.nextFloat() * 0.8f + 0.1f;
                final EntityItem entityItem = new EntityItem(world, (double)(pos.func_177958_n() + xOffset), (double)(pos.func_177956_o() + yOffset), (double)(pos.func_177952_p() + zOffset), stack.func_77946_l());
                entityItem.field_70159_w = (float)rand.nextGaussian() * 0.05f;
                entityItem.field_70181_x = (float)rand.nextGaussian() * 0.05f + 0.2f;
                entityItem.field_70179_y = (float)rand.nextGaussian() * 0.05f;
                world.func_72838_d((Entity)entityItem);
            }
        }
    }
    
    public int[] func_180463_a(final EnumFacing facing) {
        if (!this.slotsForFace.containsKey(facing)) {
            this.slotsForFace.put(facing, this.inventory.values().stream().filter(slot -> slot.canInsert() || slot.canExtract()).mapToInt(BaseSlot::getIndex).toArray());
        }
        return this.slotsForFace.get(facing);
    }
    
    public boolean func_180462_a(final int index, final ItemStack itemstack, final EnumFacing direction) {
        if (!this.func_94041_b(index, itemstack)) {
            return false;
        }
        final InventorySlot slot = this.getSlot(index);
        return slot != null && slot.canInsert(direction);
    }
    
    public boolean func_180461_b(final int index, final ItemStack itemstack, final EnumFacing direction) {
        final InventorySlot slot = this.getSlot(index);
        return slot != null && slot.canExtract(direction);
    }
    
    @Override
    public String func_70005_c_() {
        return "";
    }
    
    @Override
    public int func_70297_j_() {
        return 64;
    }
    
    public boolean func_70300_a(final EntityPlayer var1) {
        return true;
    }
    
    @Override
    public void func_174886_c(final EntityPlayer player) {
    }
    
    @Override
    public void func_174889_b(final EntityPlayer player) {
    }
    
    @Override
    public void func_174888_l() {
        for (final InventorySlot slot : this.inventory.values()) {
            slot.setContent(ItemStack.field_190927_a);
        }
        this.func_70296_d();
    }
    
    @Override
    public void func_174885_b(final int id, final int value) {
    }
    
    @Override
    public int func_174887_a_(final int id) {
        return 0;
    }
    
    @Override
    public int func_174890_g() {
        return 0;
    }
}
