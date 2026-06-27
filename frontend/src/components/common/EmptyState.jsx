export default function EmptyState({ title = 'Nothing here yet', text = 'Try a different action or filter.' }) {
  return (
    <div className="empty-state">
      <h2>{title}</h2>
      <p>{text}</p>
    </div>
  );
}
