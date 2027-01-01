# Meßy's Utils

A general utility plugin for Paper: staff chat, hideable AI chatbot messages, chat shared between servers, and a few silly commands.

It used to be called DougDougUtilUtil.

## Requirements
- Paper 26.3
- Java 25
- Optional: [LuckPerms](https://luckperms.net/), to show prefixes and suffixes in the chat sent to other servers
- Optional: [Meßy's Velocity](https://github.com/MessyPrincy/MessyV) on your proxy, to share chat between servers

## Commands
| Command | Who | Description |
| --- | --- | --- |
| `/staffchat` | Staff | Toggles staff chat, so everything you type goes to staff only |
| `/staffchat <message>` | Staff | Sends a single message to staff chat |
| `/botmessages` | Everyone | Shows or hides AI chatbot messages (hidden by default) |
| `/cat` | Everyone | Meow |
| `/roulette register` | Everyone | Joins or leaves the roulette |
| `/roulette shoot` | Staff | Kills a random player who joined the roulette |
| `/messyutils velocity <target> <yaw> <pitch> <power>` | Staff | Launches a player in a direction, with a power from 0 to 10 |

## Permissions
| Permission | Default | Description |
| --- | --- | --- |
| `messyutils.staff` | Operators | Allows the staff commands, and reading staff chat |

## Configuration
The config is in `plugins/MessyUtils/config.yml`. Restart the server after changing it.

`ai-prefix (default: "IAMAB0T")`

Chat messages starting with this prefix are treated as AI chatbot messages. Only players who turned them on with `/botmessages` see them.

`botmessages, cat, staffchat, messyutils, roulette (default: true)`

Set a command to `false` to disable it. These options are added to the file the first time the server starts.

## Sharing chat between servers
1. Install [Meßy's Velocity](https://github.com/MessyPrincy/MessyV) on your proxy.
2. Install Meßy's Utils on each Paper server, with proxy support enabled in Paper's config.

The plugin detects the proxy when it starts. Staff chat and AI chatbot messages are not sent to the other servers.

## Installation
1. Build the plugin (see below).
2. Put the jar in your server's `plugins` folder.
3. Restart the server.

## Building from source
```
git clone https://github.com/MessyPrincy/MessyUtils.git
cd MessyUtils
./gradlew build
```
On Windows, use `gradlew.bat build`. The jar is created in `build/libs`.

To try it on a local test server, run `./gradlew runServer`.
