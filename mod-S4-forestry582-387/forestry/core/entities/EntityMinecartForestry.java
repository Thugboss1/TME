// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.entities;

import forestry.core.utils.Translator;
import net.minecraft.block.Block;
import net.minecraft.util.DamageSource;
import net.minecraft.item.ItemStack;
import net.minecraft.block.state.IBlockState;
import forestry.core.gui.GuiHandler;
import net.minecraftforge.fml.common.eventhandler.Event;
import net.minecraftforge.event.entity.minecart.MinecartInteractEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraft.util.EnumHand;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.world.World;
import forestry.core.gui.IGuiHandlerEntity;
import forestry.core.tiles.ITitled;
import net.minecraft.entity.item.EntityMinecart;

public abstract class EntityMinecartForestry extends EntityMinecart implements ITitled, IGuiHandlerEntity
{
    public EntityMinecartForestry(final World world) {
        super(world);
        this.func_94096_e(true);
    }
    
    public EntityMinecartForestry(final World world, final double posX, final double posY, final double posZ) {
        super(world, posX, posY, posZ);
        this.func_94096_e(true);
    }
    
    public boolean func_184230_a(final EntityPlayer player, final EnumHand hand) {
        if (MinecraftForge.EVENT_BUS.post((Event)new MinecartInteractEvent((EntityMinecart)this, player, hand))) {
            return true;
        }
        if (!this.field_70170_p.field_72995_K) {
            GuiHandler.openGui(player, this);
        }
        return true;
    }
    
    public EntityMinecart.Type func_184264_v() {
        return EntityMinecart.Type.CHEST;
    }
    
    public boolean canBeRidden() {
        return false;
    }
    
    public boolean isPoweredCart() {
        return false;
    }
    
    public abstract IBlockState func_174897_t();
    
    public abstract ItemStack getCartItem();
    
    public void func_94095_a(final DamageSource damageSource) {
        super.func_94095_a(damageSource);
        if (this.field_70170_p.func_82736_K().func_82766_b("doEntityDrops")) {
            final Block block = this.func_174897_t().func_177230_c();
            this.func_70099_a(new ItemStack(block), 0.0f);
        }
    }
    
    public float func_70013_c() {
        return 1.0f;
    }
    
    public String func_70005_c_() {
        return Translator.translateToLocal(this.getUnlocalizedTitle());
    }
    
    public String getUnlocalizedTitle() {
        final ItemStack cartItem = this.getCartItem();
        return cartItem.func_77977_a() + ".name";
    }
    
    public int getIdOfEntity() {
        return this.func_145782_y();
    }
}
