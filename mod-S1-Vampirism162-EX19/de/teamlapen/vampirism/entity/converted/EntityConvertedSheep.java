// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity.converted;

import de.teamlapen.vampirism.api.entity.convertible.IConvertedCreature;
import net.minecraft.entity.EntityCreature;
import de.teamlapen.vampirism.api.entity.convertible.IConvertingHandler;
import net.minecraft.network.datasync.EntityDataManager;
import net.minecraft.network.datasync.DataSerializers;
import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.init.SoundEvents;
import net.minecraft.item.Item;
import net.minecraft.init.Blocks;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.item.ItemStack;
import net.minecraft.item.EnumDyeColor;
import net.minecraft.world.World;
import net.minecraft.network.datasync.DataParameter;
import net.minecraftforge.common.IShearable;
import net.minecraft.entity.passive.EntitySheep;

public class EntityConvertedSheep extends EntityConvertedCreature<EntitySheep> implements IShearable
{
    private static final DataParameter<Byte> COAT;
    private Boolean lastSheared;
    
    public EntityConvertedSheep(final World world) {
        super(world);
        this.lastSheared = null;
    }
    
    public EnumDyeColor getFleeceColor() {
        return this.nil() ? EnumDyeColor.WHITE : this.getOldCreature().func_175509_cj();
    }
    
    public boolean getSheared() {
        return ((byte)this.field_70180_af.func_187225_a((DataParameter)EntityConvertedSheep.COAT) & 0x10) != 0x0;
    }
    
    public void setSheared(final boolean sheared) {
        final byte b0 = (byte)this.field_70180_af.func_187225_a((DataParameter)EntityConvertedSheep.COAT);
        if (sheared) {
            this.field_70180_af.func_187227_b((DataParameter)EntityConvertedSheep.COAT, (Object)(byte)(b0 | 0x10));
        }
        else {
            this.field_70180_af.func_187227_b((DataParameter)EntityConvertedSheep.COAT, (Object)(byte)(b0 & 0xFFFFFFEF));
        }
    }
    
    public boolean isShearable(final ItemStack item, final IBlockAccess world, final BlockPos pos) {
        return !this.getSheared();
    }
    
    @Override
    public void func_70030_z() {
        super.func_70030_z();
        final boolean t = this.getSheared();
        if (!this.nil() && (this.lastSheared == null || this.lastSheared != t)) {
            this.lastSheared = t;
            this.getOldCreature().func_70893_e((boolean)this.lastSheared);
        }
    }
    
    public List<ItemStack> onSheared(final ItemStack item, final IBlockAccess world, final BlockPos pos, final int fortune) {
        this.setSheared(true);
        final int i = 1 + this.field_70146_Z.nextInt(3);
        final List<ItemStack> ret = new ArrayList<ItemStack>();
        for (int j = 0; j < i; ++j) {
            ret.add(new ItemStack(Item.func_150898_a(Blocks.field_150325_L), 1, this.getFleeceColor().func_176765_a()));
        }
        this.func_184185_a(SoundEvents.field_187763_eJ, 1.0f, 1.0f);
        return ret;
    }
    
    @Override
    public void func_70037_a(final NBTTagCompound nbt) {
        super.func_70037_a(nbt);
        this.setSheared(nbt.func_74767_n("Sheared"));
    }
    
    @Override
    public void func_70014_b(final NBTTagCompound nbt) {
        super.func_70014_b(nbt);
        nbt.func_74757_a("Sheared", this.getSheared());
    }
    
    protected void func_70088_a() {
        super.func_70088_a();
        this.field_70180_af.func_187214_a((DataParameter)EntityConvertedSheep.COAT, (Object)0);
    }
    
    static {
        COAT = EntityDataManager.func_187226_a((Class)EntityConvertedSheep.class, DataSerializers.field_187191_a);
    }
    
    public static class ConvertingHandler extends DefaultConvertingHandler<EntitySheep>
    {
        public ConvertingHandler() {
            super(null);
        }
        
        @Override
        public EntityConvertedCreature createFrom(final EntitySheep entity) {
            final EntityConvertedSheep creature = new EntityConvertedSheep(entity.func_130014_f_());
            this.copyImportantStuff(creature, entity);
            creature.setSheared(entity.func_70892_o());
            return creature;
        }
    }
}
