// 
// Decompiled by Procyon v0.6.0
// 

package com.feed_the_beast.ftblib.command.team;

import net.minecraftforge.server.command.CommandTreeBase;
import com.feed_the_beast.ftblib.lib.command.CmdTreeHelp;
import net.minecraft.command.ICommand;
import com.feed_the_beast.ftblib.lib.command.CmdTreeBase;

public class CmdTeam extends CmdTreeBase
{
    public CmdTeam() {
        super("team");
        this.addSubcommand((ICommand)new CmdSettings());
        this.addSubcommand((ICommand)new CmdCreate());
        this.addSubcommand((ICommand)new CmdLeave());
        this.addSubcommand((ICommand)new CmdTransferOwnership());
        this.addSubcommand((ICommand)new CmdKick());
        this.addSubcommand((ICommand)new CmdJoin());
        this.addSubcommand((ICommand)new CmdStatus());
        this.addSubcommand((ICommand)new CmdRequestInvite());
        this.addSubcommand((ICommand)new CmdDelete());
        this.addSubcommand((ICommand)new CmdCreateServerTeam());
        this.addSubcommand((ICommand)new CmdInfo());
        this.addSubcommand((ICommand)new CmdGet());
        this.addSubcommand((ICommand)new CmdList());
        this.addSubcommand((ICommand)new CmdSettingsFor());
        this.addSubcommand((ICommand)new CmdTreeHelp(this));
    }
}
