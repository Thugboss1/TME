// 
// Decompiled by Procyon v0.6.0
// 

package forestry.core.owner;

import java.io.IOException;
import net.minecraft.network.datasync.DataParameter;
import java.util.UUID;
import net.minecraft.network.PacketBuffer;
import net.minecraft.network.datasync.DataSerializers;
import com.mojang.authlib.GameProfile;
import java.util.Optional;
import net.minecraft.network.datasync.DataSerializer;

public class GameProfileDataSerializer implements DataSerializer<Optional<GameProfile>>
{
    public static final GameProfileDataSerializer INSTANCE;
    
    public static void register() {
        DataSerializers.func_187189_a((DataSerializer)GameProfileDataSerializer.INSTANCE);
    }
    
    private GameProfileDataSerializer() {
    }
    
    public void write(final PacketBuffer buf, final Optional<GameProfile> value) {
        if (!value.isPresent()) {
            buf.writeBoolean(false);
        }
        else {
            buf.writeBoolean(true);
            final GameProfile gameProfile = value.get();
            buf.func_179252_a(gameProfile.getId());
            buf.func_180714_a(gameProfile.getName());
        }
    }
    
    public Optional<GameProfile> read(final PacketBuffer buf) {
        if (buf.readBoolean()) {
            final UUID uuid = buf.func_179253_g();
            final String name = buf.func_150789_c(1024);
            final GameProfile gameProfile = new GameProfile(uuid, name);
            return Optional.of(gameProfile);
        }
        return Optional.empty();
    }
    
    public DataParameter<Optional<GameProfile>> func_187161_a(final int id) {
        return (DataParameter<Optional<GameProfile>>)new DataParameter(id, (DataSerializer)this);
    }
    
    public Optional<GameProfile> copyValue(final Optional<GameProfile> value) {
        return value;
    }
    
    static {
        INSTANCE = new GameProfileDataSerializer();
    }
}
