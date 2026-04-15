// 
// Decompiled by Procyon v0.6.0
// 

package de.teamlapen.vampirism.util;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import com.google.common.collect.Iterables;
import com.mojang.authlib.properties.Property;
import net.minecraft.tileentity.TileEntitySkull;
import net.minecraft.util.StringUtils;
import java.util.function.Consumer;
import com.mojang.authlib.GameProfile;
import java.util.concurrent.ExecutorService;

public class PlayerSkinHelper
{
    private static final ExecutorService THREAD_POOL;
    
    public static void updateGameProfileAsync(final GameProfile input, final Consumer<GameProfile> callback) {
        if (input != null && !StringUtils.func_151246_b(input.getName())) {
            if (input.isComplete() && input.getProperties().containsKey((Object)"textures")) {
                callback.accept(input);
            }
            else if (TileEntitySkull.field_184298_j != null && TileEntitySkull.field_184299_k != null) {
                PlayerSkinHelper.THREAD_POOL.submit(() -> {
                    GameProfile gameprofile = TileEntitySkull.field_184298_j.func_152655_a(input.getName());
                    if (gameprofile == null) {
                        gameprofile = input;
                    }
                    else {
                        final Property property = (Property)Iterables.getFirst((Iterable)gameprofile.getProperties().get((Object)"textures"), (Object)null);
                        if (property == null) {
                            gameprofile = TileEntitySkull.field_184299_k.fillProfileProperties(gameprofile, true);
                        }
                    }
                    callback.accept(gameprofile);
                });
            }
            else {
                callback.accept(input);
            }
        }
        else {
            callback.accept(input);
        }
    }
    
    static {
        THREAD_POOL = new ThreadPoolExecutor(0, 5, 1L, TimeUnit.MINUTES, new LinkedBlockingQueue<Runnable>());
    }
}
