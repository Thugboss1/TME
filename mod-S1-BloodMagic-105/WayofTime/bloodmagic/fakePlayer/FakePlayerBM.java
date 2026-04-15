// 
// Decompiled by Procyon v0.6.0
// 

package WayofTime.bloodmagic.fakePlayer;

import javax.annotation.Nullable;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.WorldServer;
import net.minecraftforge.common.util.FakePlayer;

public class FakePlayerBM extends FakePlayer
{
    public FakePlayerBM(final WorldServer world, final GameProfile name) {
        super(world, name);
    }
    
    public FakePlayerBM(final World world, final BlockPos pos, final GameProfile profile) {
        super(FMLCommonHandler.instance().getMinecraftServerInstance().func_71218_a(world.field_73011_w.getDimension()), profile);
        this.field_70165_t = pos.func_177958_n() + 0.5;
        this.field_70163_u = pos.func_177956_o() + 0.5;
        this.field_70161_v = pos.func_177952_p() + 0.5;
        this.field_71135_a = new FakeNetHandlerPlayServer((EntityPlayerMP)this);
    }
    
    protected void func_70670_a(final PotionEffect p_70670_1_) {
    }
    
    protected void func_70695_b(final PotionEffect effect, final boolean p_70695_2_) {
    }
    
    protected void func_70688_c(final PotionEffect effect) {
    }
    
    protected void func_184606_a_(@Nullable final ItemStack stack) {
    }
}
