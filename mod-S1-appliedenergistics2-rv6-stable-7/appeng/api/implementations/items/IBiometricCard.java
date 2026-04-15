// 
// Decompiled by Procyon v0.6.0
// 

package appeng.api.implementations.items;

import appeng.api.features.IPlayerRegistry;
import appeng.api.networking.security.ISecurityRegistry;
import appeng.api.config.SecurityPermissions;
import java.util.EnumSet;
import com.mojang.authlib.GameProfile;
import net.minecraft.item.ItemStack;

public interface IBiometricCard
{
    void setProfile(final ItemStack p0, final GameProfile p1);
    
    GameProfile getProfile(final ItemStack p0);
    
    EnumSet<SecurityPermissions> getPermissions(final ItemStack p0);
    
    boolean hasPermission(final ItemStack p0, final SecurityPermissions p1);
    
    void removePermission(final ItemStack p0, final SecurityPermissions p1);
    
    void addPermission(final ItemStack p0, final SecurityPermissions p1);
    
    void registerPermissions(final ISecurityRegistry p0, final IPlayerRegistry p1, final ItemStack p2);
}
