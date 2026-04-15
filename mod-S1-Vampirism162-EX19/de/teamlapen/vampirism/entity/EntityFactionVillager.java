// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.entity;

import net.minecraft.entity.IMerchant;
import net.minecraft.village.MerchantRecipeList;
import javax.annotation.Nonnull;
import net.minecraft.entity.passive.EntityVillager;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.util.text.ITextComponent;
import net.minecraft.world.World;
import de.teamlapen.vampirism.api.entity.factions.IFactionEntity;

public abstract class EntityFactionVillager extends EntityVillagerVampirism implements IFactionEntity
{
    private int tradingLevel;
    
    public EntityFactionVillager(final World worldIn) {
        super(worldIn);
        this.tradingLevel = 0;
    }
    
    public EntityFactionVillager(final World worldIn, final int professionId) {
        super(worldIn, professionId);
        this.tradingLevel = 0;
    }
    
    public boolean func_94059_bO() {
        return true;
    }
    
    public ITextComponent func_145748_c_() {
        final ITextComponent name = super.func_145748_c_();
        name.func_150256_b().func_150238_a(this.getFaction().getChatColor());
        return name;
    }
    
    @Override
    public EntityLivingBase getRepresentingEntity() {
        return (EntityLivingBase)this;
    }
    
    @Nonnull
    protected EntityVillager.ITradeList[] getTrades(final int level) {
        return new EntityVillager.ITradeList[0];
    }
    
    protected final void func_175554_cu() {
        ++this.tradingLevel;
        if (this.field_70963_i == null) {
            this.field_70963_i = new MerchantRecipeList();
        }
        final EntityVillager.ITradeList[] trades2;
        final EntityVillager.ITradeList[] trades = trades2 = this.getTrades(this.tradingLevel - 1);
        for (final EntityVillager.ITradeList trade : trades2) {
            trade.func_190888_a((IMerchant)this, this.field_70963_i, this.field_70146_Z);
        }
    }
}
