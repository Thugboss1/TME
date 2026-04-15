// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.tile;

import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import net.minecraft.block.Block;
import net.minecraft.util.math.AxisAlignedBB;
import WayofTime.bloodmagic.api.impl.recipe.RecipeAlchemyArray;
import net.minecraft.tileentity.TileEntity;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffectCraftingNew;
import WayofTime.bloodmagic.api.impl.BloodMagicAPI;
import net.minecraft.nbt.NBTBase;
import WayofTime.bloodmagic.core.registry.AlchemyArrayRecipeRegistry;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.entity.Entity;
import net.minecraft.block.state.IBlockState;
import WayofTime.bloodmagic.alchemyArray.AlchemyArrayEffect;
import net.minecraft.util.EnumFacing;
import WayofTime.bloodmagic.iface.IAlchemyArray;
import net.minecraft.util.ITickable;

public class TileAlchemyArray extends TileInventory implements ITickable, IAlchemyArray
{
    public boolean isActive;
    public int activeCounter;
    public EnumFacing rotation;
    public int rotateCooldown;
    private String key;
    public AlchemyArrayEffect arrayEffect;
    private boolean doDropIngredients;
    
    public TileAlchemyArray() {
        super(2, "alchemyArray");
        this.isActive = false;
        this.activeCounter = 0;
        this.rotation = EnumFacing.field_176754_o[0];
        this.rotateCooldown = 0;
        this.key = "empty";
        this.doDropIngredients = true;
    }
    
    public void onEntityCollidedWithBlock(final IBlockState state, final Entity entity) {
        if (this.arrayEffect != null) {
            this.arrayEffect.onEntityCollidedWithBlock(this, this.func_145831_w(), this.field_174879_c, state, entity);
        }
    }
    
    @Override
    public void deserialize(final NBTTagCompound tagCompound) {
        super.deserialize(tagCompound);
        this.isActive = tagCompound.func_74767_n("isActive");
        this.activeCounter = tagCompound.func_74762_e("activeCounter");
        this.key = tagCompound.func_74779_i("key");
        if (!tagCompound.func_74764_b("doDropIngredients")) {
            this.doDropIngredients = true;
        }
        else {
            this.doDropIngredients = tagCompound.func_74767_n("doDropIngredients");
        }
        this.rotation = EnumFacing.field_176754_o[tagCompound.func_74762_e("direction")];
        final NBTTagCompound arrayTag = tagCompound.func_74775_l("arrayTag");
        this.arrayEffect = AlchemyArrayRecipeRegistry.getAlchemyArrayEffect(this.key);
        if (this.arrayEffect != null) {
            this.arrayEffect.readFromNBT(arrayTag);
        }
    }
    
    @Override
    public NBTTagCompound serialize(final NBTTagCompound tagCompound) {
        super.serialize(tagCompound);
        tagCompound.func_74757_a("isActive", this.isActive);
        tagCompound.func_74768_a("activeCounter", this.activeCounter);
        tagCompound.func_74778_a("key", "".equals(this.key) ? "empty" : this.key);
        tagCompound.func_74757_a("doDropIngredients", this.doDropIngredients);
        tagCompound.func_74768_a("direction", this.rotation.func_176736_b());
        final NBTTagCompound arrayTag = new NBTTagCompound();
        if (this.arrayEffect != null) {
            this.arrayEffect.writeToNBT(arrayTag);
        }
        tagCompound.func_74782_a("arrayTag", (NBTBase)arrayTag);
        return tagCompound;
    }
    
    @Override
    public int func_70297_j_() {
        return 1;
    }
    
    public void setItemDrop(final boolean dropItems) {
        this.doDropIngredients = dropItems;
    }
    
    public void func_73660_a() {
        if (this.isActive && this.attemptCraft()) {
            ++this.activeCounter;
        }
        else {
            this.isActive = false;
            this.doDropIngredients = true;
            this.activeCounter = 0;
            this.arrayEffect = null;
            this.key = "empty";
        }
        if (this.rotateCooldown > 0) {
            --this.rotateCooldown;
        }
    }
    
    @Override
    public void dropItems() {
        if (this.arrayEffect == null || this.doDropIngredients) {
            super.dropItems();
        }
    }
    
    public boolean attemptCraft() {
        final AlchemyArrayEffect effect = AlchemyArrayRecipeRegistry.getAlchemyArrayEffect(this.func_70301_a(0), this.func_70301_a(1));
        if (effect != null) {
            if (this.arrayEffect == null) {
                this.arrayEffect = effect;
                this.key = effect.getKey();
            }
            else {
                final String effectKey = effect.getKey();
                if (!effectKey.equals(this.key)) {
                    this.arrayEffect = effect;
                    this.key = effect.getKey();
                }
            }
        }
        else {
            final RecipeAlchemyArray recipe = BloodMagicAPI.INSTANCE.getRecipeRegistrar().getAlchemyArray(this.func_70301_a(0), this.func_70301_a(1));
            if (recipe == null) {
                return false;
            }
            final AlchemyArrayEffect newEffect = new AlchemyArrayEffectCraftingNew(recipe);
            if (this.arrayEffect == null) {
                this.arrayEffect = newEffect;
                this.key = newEffect.key;
            }
            else if (!newEffect.key.equals(this.key)) {
                this.arrayEffect = newEffect;
                this.key = newEffect.key;
            }
        }
        if (this.arrayEffect != null) {
            this.isActive = true;
            if (this.arrayEffect.update(this, this.activeCounter)) {
                this.func_70298_a(0, 1);
                this.func_70298_a(1, 1);
                this.func_145831_w().func_175698_g(this.func_174877_v());
            }
            return true;
        }
        return false;
    }
    
    public EnumFacing getRotation() {
        return this.rotation;
    }
    
    public void setRotation(final EnumFacing rotation) {
        this.rotation = rotation;
    }
    
    @SideOnly(Side.CLIENT)
    public AxisAlignedBB getRenderBoundingBox() {
        return Block.field_185505_j.func_186670_a(this.func_174877_v());
    }
}
