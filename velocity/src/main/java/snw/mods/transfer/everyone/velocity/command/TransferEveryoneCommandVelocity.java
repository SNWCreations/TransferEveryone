package snw.mods.transfer.everyone.velocity.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.arguments.StringArgumentType;
import com.mojang.brigadier.tree.LiteralCommandNode;
import com.velocitypowered.api.command.BrigadierCommand;
import com.velocitypowered.api.command.CommandSource;
import snw.mods.transfer.everyone.command.TransferEveryoneCommand;
import snw.mods.transfer.everyone.velocity.platform.VelocityCommandSender;

import java.util.List;

import static com.velocitypowered.api.command.BrigadierCommand.*;

public class TransferEveryoneCommandVelocity {
    public static BrigadierCommand create() {
        LiteralCommandNode<CommandSource> node = literalArgumentBuilder("transfereveryone")
                .requires(it -> it.hasPermission("transfereveryone.use"))
                .then(
                        requiredArgumentBuilder("target", StringArgumentType.word())
                                .suggests((ctx, builder) -> {
                                    VelocityCommandSender src = new VelocityCommandSender(ctx.getSource());
                                    String input = builder.getInput();
                                    List<String> suggestions = TransferEveryoneCommand.tabComplete(src, input);
                                    for (String suggestion : suggestions) {
                                        builder.suggest(suggestion);
                                    }
                                    return builder.buildFuture();
                                })
                                .executes(ctx -> {
                                    VelocityCommandSender src = new VelocityCommandSender(ctx.getSource());
                                    String target = ctx.getArgument("target", String.class);
                                    boolean succeed = TransferEveryoneCommand.execute(src, target);
                                    return succeed ? Command.SINGLE_SUCCESS : 0;
                                })
                )
                .build();
        return new BrigadierCommand(node);
    }
}
