// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import javax.annotation.Nullable;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;
import com.mojang.authlib.GameProfile;

public interface IPlayerFace
{
    @SideOnly(Side.CLIENT)
    @Nullable
    GameProfile getPlayerFaceProfile();
}
