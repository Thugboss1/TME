// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.client.teamsgui;

import com.feed_the_beast.ftblib.lib.data.ForgeTeam;
import com.feed_the_beast.ftblib.lib.icon.Icon;
import com.feed_the_beast.ftblib.lib.EnumTeamColor;
import net.minecraft.util.text.ITextComponent;
import com.feed_the_beast.ftblib.lib.io.DataIn;
import com.feed_the_beast.ftblib.lib.io.DataOut;
import com.feed_the_beast.ftblib.lib.util.FinalIDObject;

public class PublicTeamData extends FinalIDObject implements Comparable<PublicTeamData>
{
    public static final DataOut.Serializer<PublicTeamData> SERIALIZER;
    public static final DataIn.Deserializer<PublicTeamData> DESERIALIZER;
    public final ITextComponent displayName;
    public final String description;
    public final EnumTeamColor color;
    public final Icon icon;
    public Type type;
    
    public PublicTeamData(final DataIn data) {
        super(data.readString());
        this.displayName = data.readTextComponent();
        this.description = data.readString();
        this.color = EnumTeamColor.NAME_MAP.read(data);
        this.icon = data.readIcon();
        this.type = Type.values()[data.readUnsignedByte()];
    }
    
    public PublicTeamData(final ForgeTeam team, final Type c) {
        super(team.getId());
        this.displayName = team.getTitle();
        this.description = team.getDesc();
        this.color = team.getColor();
        this.icon = team.getIcon();
        this.type = c;
    }
    
    @Override
    public int compareTo(final PublicTeamData o) {
        int i = this.type.compareTo(o.type);
        if (i == 0) {
            i = this.displayName.func_150260_c().compareToIgnoreCase(o.displayName.func_150260_c());
        }
        return i;
    }
    
    static {
        SERIALIZER = ((data, d) -> {
            data.writeString(d.getId());
            data.writeTextComponent(d.displayName);
            data.writeString(d.description);
            EnumTeamColor.NAME_MAP.write(data, d.color);
            data.writeIcon(d.icon);
            data.writeByte(d.type.ordinal());
            return;
        });
        DESERIALIZER = PublicTeamData::new;
    }
    
    public enum Type
    {
        CAN_JOIN, 
        REQUESTING_INVITE, 
        NEEDS_INVITE, 
        ENEMY;
    }
}
