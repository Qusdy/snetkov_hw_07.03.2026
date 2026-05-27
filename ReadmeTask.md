
# Запуск

docker compose up -d + запуск Application ручной

## Также я убрал подтверждение почты, чтобы быстро можно было зарегистрировать пользователя, поэтому можно ничего не добавлять в application.yaml

# Как тестировал админа

## Админ создается миграцией (admin admin) - username + пароль

Через браузер заходил на админа и делал запросы из консоли + get запрос на localhost:8080/admin/messages проверил (у обычных пользователей 403)

Сделал страницу с обработкой ошибки access-denied

```javascript
// DELETE запрос из консоли браузера
fetch('/admin/messages/2', {
method: 'DELETE',
headers: {
'Content-Type': 'application/json'
},
credentials: 'include'
}).then(response => {
console.log('Status:', response.status);
if (response.ok) {
console.log('Message deleted!');
}
});
```

## В требованиях не написано, что надо применять поиск, но я сделал в chat/public