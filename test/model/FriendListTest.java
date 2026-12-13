package model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class FriendListTest
{
  @Test void getFriendTest()
  {
    FriendList friendList = new FriendList();

    Friend friend1 = new Friend("Yaroslav");
    Friend friend2 = new Friend("Vladislav");
    friendList.addFriend(friend1);
    friendList.addFriend(friend2);

    assertDoesNotThrow(() -> friendList.getFriend(0));
    assertEquals(friend1, friendList.getFriend(0));
    assertDoesNotThrow(() -> friendList.getFriend(1));
    assertEquals(friend2, friendList.getFriend(1));

    assertThrows(IllegalArgumentException.class, () -> friendList.getFriend(-1));
    assertThrows(IllegalArgumentException.class, () -> friendList.getFriend(2));
    assertThrows(IllegalArgumentException.class, () -> friendList.getFriend(3));
  }

  @Test void getFriendByNameTest()
  {
    FriendList friendList = new FriendList();
    Friend friend1 = new Friend("Yaroslav");
    Friend friend2 = new Friend("Vladislav");
    friendList.addFriend(friend1);
    friendList.addFriend(friend2);

    assertEquals(friend2, friendList.getFriendByName("Vladislav"));

    assertThrows(IllegalArgumentException.class, () -> friendList.getFriendByName(null));
    assertThrows(IllegalArgumentException.class, () -> friendList.getFriendByName(""));
    assertThrows(IllegalArgumentException.class, () -> friendList.getFriendByName(" "));
    assertThrows(IllegalArgumentException.class, () -> friendList.getFriendByName("Bob"));
  }

  @Test void addFriendTest()
  {
    FriendList friendList = new FriendList();

    Friend friend1 = new Friend("Yaroslav");
    Friend friend2 = new Friend("Vladislav");

    assertThrows(IllegalArgumentException.class, () -> friendList.addFriend(null));

    assertDoesNotThrow(() -> friendList.addFriend(friend1));
    assertDoesNotThrow(() -> friendList.addFriend(friend2));

    assertEquals(friend1, friendList.getFriends().get(0));
    assertEquals(friend2, friendList.getFriends().get(1));

    Friend friend3 = new Friend("Vladislav");
    assertThrows(IllegalArgumentException.class, () -> friendList.addFriend(friend3));
  }

  @Test void removeContentUnitTest()
  {
    FriendList friendList = new FriendList();

    Friend friend1 = new Friend("Yaroslav");
    Friend friend2 = new Friend("Vladislav");
    Friend friend3 = new Friend("Yaroslav");

    assertThrows(IllegalArgumentException.class, () -> friendList.removeFriend(null));

    friendList.addFriend(friend1);
    assertEquals(friend1, friendList.getFriends().get(0));
    friendList.addFriend(friend2);
    assertEquals(friend2, friendList.getFriends().get(1));

    friendList.removeFriend(friend3);
    assertEquals(friend2, friendList.getFriends().get(0));
  }

  @Test void editFriendTest()
  {
    FriendList friendList = new FriendList();

    Friend friend1 = new Friend("Yaroslav");
    friendList.addFriend(friend1);
    Friend friend2 = new Friend("Vladislav");

    assertThrows(IllegalArgumentException.class, () -> friendList.editFriend(null, friend2));
    assertThrows(IllegalArgumentException.class, () -> friendList.editFriend(friend1, null));
    assertThrows(IllegalArgumentException.class, () -> friendList.editFriend(friend2, new Friend("Bob")));

    assertDoesNotThrow(() -> friendList.editFriend(friend1, friend2));
    assertEquals(new Friend("Vladislav"), friendList.getFriend(0));

    friendList.addFriend(new Friend("Bob"));
    assertThrows(IllegalArgumentException.class, () -> friendList.editFriend(friend1, new Friend("Bob")));
  }
}