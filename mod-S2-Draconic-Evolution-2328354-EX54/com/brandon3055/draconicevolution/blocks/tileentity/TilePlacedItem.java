// 
// Decompiled by Procyon v0.6.0
// 

package com.brandon3055.draconicevolution.blocks.tileentity;

import net.minecraft.util.text.TextComponentString;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.nbt.NBTBase;
import net.minecraft.nbt.NBTTagList;
import net.minecraft.item.ItemBlock;
import net.minecraft.inventory.IInventory;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.nbt.NBTTagCompound;
import java.util.Collection;
import com.google.common.collect.ImmutableList;
import codechicken.lib.vec.Translation;
import java.util.ArrayList;
import java.util.Iterator;
import net.minecraft.block.state.IBlockState;
import net.minecraft.block.properties.IProperty;
import com.brandon3055.draconicevolution.blocks.PlacedItem;
import codechicken.lib.vec.Rotation;
import net.minecraft.block.Block;
import com.brandon3055.draconicevolution.DEFeatures;
import net.minecraft.tileentity.TileEntity;
import com.brandon3055.draconicevolution.lib.DESoundHandler;
import net.minecraft.util.SoundCategory;
import net.minecraft.init.SoundEvents;
import com.brandon3055.brandonscore.lib.Vec3D;
import net.minecraft.item.ItemStack;
import com.brandon3055.brandonscore.utils.FeatureUtils;
import net.minecraft.entity.Entity;
import codechicken.lib.vec.Vector3;
import com.brandon3055.draconicevolution.utils.LogHelper;
import com.brandon3055.draconicevolution.integration.ModHelper;
import net.minecraft.entity.player.EntityPlayer;
import java.util.LinkedList;
import codechicken.lib.vec.Cuboid6;
import com.brandon3055.brandonscore.lib.datamanager.IManagedData;
import codechicken.lib.vec.Transformation;
import java.util.List;
import codechicken.lib.raytracer.IndexedCuboid6;
import net.minecraft.util.EnumFacing;
import com.brandon3055.brandonscore.lib.datamanager.ManagedBool;
import com.brandon3055.brandonscore.lib.datamanager.ManagedByte;
import codechicken.lib.raytracer.ICuboidProvider;
import com.brandon3055.brandonscore.blocks.TileBCBase;

public class TilePlacedItem extends TileBCBase implements ICuboidProvider
{
    public final ManagedByte displayCount;
    public final ManagedBool toolDisplay;
    public final ManagedBool altRenderMode;
    public final ManagedByte[] rotation;
    public EnumFacing facing;
    private boolean[] isBlock;
    public PlacedItemInventory inventory;
    private IndexedCuboid6 blockBounds;
    private List<IndexedCuboid6> indexedCuboids;
    private static final Transformation[] rotations;
    
    public TilePlacedItem() {
        this.displayCount = (ManagedByte)this.register("displayCount", (IManagedData)new ManagedByte(1)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.toolDisplay = (ManagedBool)this.register("toolDisplay", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.altRenderMode = (ManagedBool)this.register("altRenderMode", (IManagedData)new ManagedBool(false)).saveToTile().syncViaTile().trigerUpdate().finish();
        this.rotation = new ManagedByte[4];
        this.facing = EnumFacing.NORTH;
        this.isBlock = new boolean[] { false, false, false, false };
        this.inventory = new PlacedItemInventory(this);
        this.blockBounds = new IndexedCuboid6((Object)0, new Cuboid6(0.0, 0.0, 0.0, 1.0, 1.0, 1.0));
        this.indexedCuboids = new LinkedList<IndexedCuboid6>();
        for (int i = 0; i < this.rotation.length; ++i) {
            this.rotation[i] = (ManagedByte)this.register("rotation" + i, (IManagedData)new ManagedByte(0)).saveToTile().syncViaTile().trigerUpdate().finish();
        }
    }
    
    public void handleClick(final int hit, final EntityPlayer player) {
        if (!player.func_184614_ca().func_190926_b() && ModHelper.isWrench(player.func_184614_ca())) {
            this.altRenderMode.value = !this.altRenderMode.value;
            LogHelper.dev(this.altRenderMode);
            super.update();
            return;
        }
        if (!player.func_70093_af()) {
            if (hit == 0) {
                for (int i = 0; i < this.inventory.func_70302_i_(); ++i) {
                    FeatureUtils.dropItemNoDellay(this.inventory.func_70301_a(i), this.field_145850_b, Vector3.fromEntity((Entity)player));
                }
                this.inventory.stacks.clear();
                this.field_145850_b.func_175698_g(this.field_174879_c);
            }
            else if (!this.inventory.func_70301_a(hit - 1).func_190926_b()) {
                FeatureUtils.dropItemNoDellay(this.inventory.func_70301_a(hit - 1), this.field_145850_b, Vector3.fromEntity((Entity)player));
                this.inventory.func_70299_a(hit - 1, ItemStack.field_190927_a);
            }
            return;
        }
        if (hit == -1) {
            return;
        }
        final int index = hit - 1;
        if (index >= 0 && index < this.rotation.length) {
            final ManagedByte managedByte = this.rotation[index];
            ++managedByte.value;
            DESoundHandler.playSoundFromServer(this.field_145850_b, Vec3D.getCenter(this.field_174879_c), SoundEvents.field_187632_cP, SoundCategory.PLAYERS, 1.0f, 0.9f + this.field_145850_b.field_73012_v.nextFloat() * 0.2f, false, 24.0);
            super.update();
        }
    }
    
    public void breakBlock() {
        for (int i = 0; i < this.inventory.func_70302_i_(); ++i) {
            FeatureUtils.dropItemNoDellay(this.inventory.func_70301_a(i), this.field_145850_b, Vector3.fromTileCenter((TileEntity)this));
        }
        this.inventory.stacks.clear();
    }
    
    private synchronized void calculateBounds() {
        final IBlockState state = this.getState((Block)DEFeatures.placedItem);
        final Cuboid6 box = new Cuboid6(0.5, 0.0, 0.5, 0.5, 0.0, 0.5).apply(Rotation.sideRotations[((EnumFacing)state.func_177229_b((IProperty)PlacedItem.FACING)).func_176745_a()].at(Vector3.center));
        int i = 0;
        for (final Cuboid6 cuboid : this.indexedCuboids) {
            ++i;
            box.enclose(cuboid);
        }
        if (this.facing.func_176743_c() == EnumFacing.AxisDirection.NEGATIVE) {
            box.setSide(this.facing.func_176745_a() ^ 0x1, 0.01);
        }
        else {
            box.setSide(this.facing.func_176745_a() ^ 0x1, 0.99);
        }
        if (i > 1) {
            final EnumFacing.Axis axis = this.facing.func_176740_k();
            box.expand(new Vector3((axis == EnumFacing.Axis.X) ? -0.02 : 0.03, (axis == EnumFacing.Axis.Y) ? -0.02 : 0.03, (axis == EnumFacing.Axis.Z) ? -0.02 : 0.03));
        }
        this.blockBounds = new IndexedCuboid6((Object)0, box);
    }
    
    private synchronized void recalculateCuboids() {
        final IBlockState state = this.field_145850_b.func_180495_p(this.func_174877_v());
        if (state.func_177230_c() != DEFeatures.placedItem) {
            return;
        }
        this.indexedCuboids = new ArrayList<IndexedCuboid6>();
        final double scale = (this.displayCount.value == 1 && (this.toolDisplay.value || this.altRenderMode.value)) ? 0.2 : 0.32;
        final Transformation rotation = TilePlacedItem.rotations[((EnumFacing)state.func_177229_b((IProperty)PlacedItem.FACING)).func_176745_a()].at(Vector3.center);
        final double offset = 0.225;
        final double blockH = 0.36;
        final double itemH = 0.03;
        if (this.displayCount.value == 1) {
            this.indexedCuboids.add(new IndexedCuboid6((Object)1, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[0] ? blockH : itemH).apply(rotation)));
        }
        else if (this.displayCount.value == 2) {
            this.indexedCuboids.add(new IndexedCuboid6((Object)1, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[0] ? blockH : itemH).apply((Transformation)new Translation(-offset, 0.0, 0.0).with(rotation))));
            this.indexedCuboids.add(new IndexedCuboid6((Object)2, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[1] ? blockH : itemH).apply((Transformation)new Translation(offset, 0.0, 0.0).with(rotation))));
        }
        else if (this.displayCount.value == 3) {
            this.indexedCuboids.add(new IndexedCuboid6((Object)1, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[0] ? blockH : itemH).apply((Transformation)new Translation(0.0, offset, 0.0).with(rotation))));
            this.indexedCuboids.add(new IndexedCuboid6((Object)2, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[1] ? blockH : itemH).apply((Transformation)new Translation(-offset, -offset, 0.0).with(rotation))));
            this.indexedCuboids.add(new IndexedCuboid6((Object)3, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[2] ? blockH : itemH).apply((Transformation)new Translation(offset, -offset, 0.0).with(rotation))));
        }
        else if (this.displayCount.value == 4) {
            this.indexedCuboids.add(new IndexedCuboid6((Object)1, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[0] ? blockH : itemH).apply((Transformation)new Translation(-offset, offset, 0.0).with(rotation))));
            this.indexedCuboids.add(new IndexedCuboid6((Object)2, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[1] ? blockH : itemH).apply((Transformation)new Translation(offset, offset, 0.0).with(rotation))));
            this.indexedCuboids.add(new IndexedCuboid6((Object)3, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[2] ? blockH : itemH).apply((Transformation)new Translation(-offset, -offset, 0.0).with(rotation))));
            this.indexedCuboids.add(new IndexedCuboid6((Object)4, new Cuboid6(scale, scale, 0.0, 1.0 - scale, 1.0 - scale, this.isBlock[3] ? blockH : itemH).apply((Transformation)new Translation(offset, -offset, 0.0).with(rotation))));
        }
        this.indexedCuboids = (List<IndexedCuboid6>)ImmutableList.copyOf((Collection)this.indexedCuboids);
    }
    
    public synchronized List<IndexedCuboid6> getCachedRenderCuboids() {
        if (this.indexedCuboids.isEmpty()) {
            this.recalculateCuboids();
        }
        return this.indexedCuboids;
    }
    
    public synchronized List<IndexedCuboid6> getIndexedCuboids() {
        this.recalculateCuboids();
        this.calculateBounds();
        final List<IndexedCuboid6> list = new ArrayList<IndexedCuboid6>();
        list.add(this.blockBounds);
        list.addAll(this.indexedCuboids);
        return list;
    }
    
    public void updateBlock() {
        super.updateBlock();
        this.recalculateCuboids();
    }
    
    public void writeExtraNBT(final NBTTagCompound compound) {
        super.writeExtraNBT(compound);
        compound.func_74774_a("Facing", (byte)this.facing.func_176745_a());
        for (int i = 0; i < this.isBlock.length; ++i) {
            compound.func_74757_a("IsBlock" + i, this.isBlock[i]);
        }
        this.inventory.toNBT(compound);
    }
    
    public void readExtraNBT(final NBTTagCompound compound) {
        super.readExtraNBT(compound);
        this.facing = EnumFacing.func_82600_a((int)compound.func_74771_c("Facing"));
        for (int i = 0; i < this.isBlock.length; ++i) {
            this.isBlock[i] = compound.func_74767_n("IsBlock" + i);
        }
        this.inventory.fromNBT(compound);
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return new AxisAlignedBB(this.field_174879_c.func_177982_a(-1, -1, -1), this.field_174879_c.func_177982_a(2, 2, 2));
    }
    
    static {
        rotations = new Transformation[] { Rotation.sideRotations[3], Rotation.sideRotations[2], Rotation.sideRotations[0], Rotation.sideRotations[1], Rotation.quarterRotations[3], Rotation.quarterRotations[1] };
    }
    
    public static class PlacedItemInventory implements IInventory
    {
        private LinkedList<ItemStack> stacks;
        private TilePlacedItem tile;
        
        public PlacedItemInventory(final TilePlacedItem tile) {
            this.stacks = new LinkedList<ItemStack>();
            this.tile = tile;
        }
        
        public void func_70299_a(final int index, final ItemStack stack) {
            this.setSlot(index, stack);
            int count = 0;
            for (int i = 0; i < this.func_70302_i_(); ++i) {
                if (!this.func_70301_a(i).func_190926_b()) {
                    this.tile.isBlock[i] = (this.func_70301_a(i).func_77973_b() instanceof ItemBlock);
                    ++count;
                }
            }
            if (count == 0) {
                this.tile.field_145850_b.func_175698_g(this.tile.func_174877_v());
            }
            else {
                this.tile.displayCount.value = (byte)count;
                final ItemStack stack2 = this.func_70301_a(0);
                this.tile.toolDisplay.value = (count == 1 && stack2.func_77973_b().func_77616_k(stack2));
                this.tile.update();
                this.tile.updateBlock();
            }
        }
        
        public int func_70302_i_() {
            return 4;
        }
        
        public ItemStack func_70301_a(final int index) {
            return (index >= 0 && index < this.stacks.size() && this.stacks.get(index) != null) ? this.stacks.get(index) : ItemStack.field_190927_a;
        }
        
        private void setSlot(final int index, final ItemStack stack) {
            if (index < 0 || index >= 4) {
                return;
            }
            if (stack.func_190926_b()) {
                if (index < this.stacks.size()) {
                    this.stacks.remove(index);
                }
            }
            else if (index < this.stacks.size()) {
                this.stacks.set(index, stack);
            }
            else {
                this.stacks.add(stack);
            }
            this.func_70296_d();
        }
        
        protected void toNBT(final NBTTagCompound compound) {
            final NBTTagList itemList = new NBTTagList();
            for (final ItemStack stack : this.stacks) {
                if (stack.func_190926_b()) {
                    continue;
                }
                itemList.func_74742_a((NBTBase)stack.func_77955_b(new NBTTagCompound()));
            }
            compound.func_74782_a("InventoryStacks", (NBTBase)itemList);
        }
        
        protected void fromNBT(final NBTTagCompound compound) {
            this.stacks.clear();
            final NBTTagList itemList = compound.func_150295_c("InventoryStacks", 10);
            for (int i = 0; i < itemList.func_74745_c(); ++i) {
                this.stacks.add(new ItemStack(itemList.func_150305_b(i)));
            }
        }
        
        public ItemStack func_70304_b(final int index) {
            final ItemStack stack = this.func_70301_a(index);
            this.func_70299_a(index, ItemStack.field_190927_a);
            return stack;
        }
        
        public boolean func_191420_l() {
            return this.stacks.isEmpty();
        }
        
        public ItemStack func_70298_a(final int index, final int count) {
            ItemStack stack;
            if (index >= 0 && index < this.stacks.size() && !this.stacks.get(index).func_190926_b() && count > 0) {
                stack = this.stacks.get(index).func_77979_a(count);
            }
            else {
                stack = ItemStack.field_190927_a;
            }
            if (!stack.func_190926_b()) {
                this.func_70296_d();
            }
            return stack;
        }
        
        public int func_70297_j_() {
            return 64;
        }
        
        public void func_70296_d() {
            this.tile.func_70296_d();
        }
        
        public boolean func_70300_a(final EntityPlayer player) {
            return true;
        }
        
        public void func_174889_b(final EntityPlayer player) {
        }
        
        public void func_174886_c(final EntityPlayer player) {
        }
        
        public boolean func_94041_b(final int index, final ItemStack stack) {
            return true;
        }
        
        public int func_174887_a_(final int id) {
            return 0;
        }
        
        public void func_174885_b(final int id, final int value) {
        }
        
        public int func_174890_g() {
            return 0;
        }
        
        public void func_174888_l() {
            this.stacks.clear();
            this.tile.field_145850_b.func_175698_g(this.tile.func_174877_v());
        }
        
        public String func_70005_c_() {
            return "";
        }
        
        public boolean func_145818_k_() {
            return false;
        }
        
        public ITextComponent func_145748_c_() {
            return (ITextComponent)new TextComponentString("");
        }
    }
}
