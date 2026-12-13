package RenameMe.Rules;

import RenameMe.Route.Position;

//Strategy wormholerule
public interface WormholeRule {
    Position apply(Position landed);
}