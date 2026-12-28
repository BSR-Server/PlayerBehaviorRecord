# Player Behavior Record

[![License](https://shields.io/github/license/BSR-Server/PlayerBehaviorRecord?label=License)](https://github.com/BSR-Server/PlayerBehaviorRecord/blob/master/LICENSE)
[![Modrinth](https://img.shields.io/modrinth/v/ciA0JPWg?logo=modrinth&label=Modrinth&color=%2300AF5C)](https://modrinth.com/mod/player-behavior-record)
[![Release](https://shields.io/github/v/release/BSR-Server/PlayerBehaviorRecord?display_name=tag&include_prereleases&label=Release)](https://github.com/BSR-Server/PlayerBehaviorRecord/releases/latest)

> Record player behavior and send to [kafka](https://kafka.apache.org/).

Supports Minecraft 1.16.x and 1.19.x.

## Configuration

### `threadPoolSize`

Thread pool size.

Default: `4`

### `serverName`

Server name, if you need install this mod on multiple servers, this could be used to identify which server the record is from.

Default: `server`

### `dataPointIntervalMs`

Interval of data points for periodic record in milliseconds.

Default: `500`

### `kafkaBootstrapServers`

Kafka bootstrap servers.

Default: `localhost:9092`

### `kafkaReconnectBackoffMaxMs`

Kafka reconnect backoff max ms.

Default: `5000`

### `kafkaLingerMs`

Kafka producer linger time in milliseconds.

Default: `500`

### `kafkaTopic`

Kafka topic name.

## Features

### Player Location

Record player location with fixed interval.

Key: `player_location`

Value:

```json
{
  "time": "2024-01-01T00:00:00.000Z",
  "serverName": "server",
  "playerUUID": "00000000-0000-0000-0000-000000000000",
  "playerName": "player",
  "world": "minecraft:overworld",
  "x": 0.0,
  "y": 0.0,
  "z": 0.0
}
```

### Player Activity

Record player login/logout.and online time.

Key: `player_activity`

Value:

```json
{
  "time": "2024-01-01T00:00:00.000Z",
  "serverName": "server",
  "playerUUID": "00000000-0000-0000-0000-000000000000",
  "playerName": "player",
  "loginIP": "127.0.0.1",
  "loginAt": "2024-01-01T00:00:00.000Z",
  "logoutAt": "2024-01-01T00:00:00.000Z",
  "onlineDurationSeconds": 0
}
```
